package com.sylg.sylgresource.utils;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.OSSObject;  // 注意：OSSObject 在 model 包下
import com.aliyun.oss.model.ObjectMetadata;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 阿里云 OSS 文件上传工具类（完整修复版）
 * 修复内容：
 * 1. 解决 OSSObject 资源泄漏问题
 * 2. 完善 uploadFile(InputStream) 方法，增加 contentLength 参数
 * 3. 优化异常处理和资源管理
 */
@Component
public class AliyunOssUtil {

    @Value("${aliyun.oss.endpoint}")
    private String endpoint;

    @Value("${aliyun.oss.access-key-id}")
    private String accessKeyId;

    @Value("${aliyun.oss.access-key-secret}")
    private String accessKeySecret;

    @Value("${aliyun.oss.bucket-name}")
    private String bucketName;

    @Value("${aliyun.oss.url-prefix}")
    private String urlPrefix;

    private OSS ossClient;

    /** 单例实例，用于支持静态方法调用 */
    private static AliyunOssUtil instance;

    @PostConstruct
    public void init() {
        ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        instance = this;
    }

    @PreDestroy
    public void destroy() {
        if (ossClient != null) {
            ossClient.shutdown();
        }
    }

    /** 核心上传方法（私有，非静态） */
    private String uploadCore(MultipartFile file, String directory) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IOException("上传文件不能为空");
        }

        String originalFilename = file.getOriginalFilename();
        if (StringUtils.isBlank(originalFilename)) {
            throw new IOException("上传文件名不能为空");
        }

        String suffix = originalFilename.contains(".")
                ? originalFilename.substring(originalFilename.lastIndexOf("."))
                : "";

        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
        String objectName = directory + uuid + suffix;

        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentLength(file.getSize());
        metadata.setContentType(file.getContentType());

        ossClient.putObject(bucketName, objectName, file.getInputStream(), metadata);

        return urlPrefix + objectName;
    }

    // ==================== 原有上传静态方法 ====================

    /**
     * 上传图片文件
     */
    public static String uploadImage(MultipartFile file) throws IOException {
        checkInstance();
        return instance.uploadCore(file, "images/");
    }

    /**
     * 上传文档文件
     */
    public static String uploadDocument(MultipartFile file) throws IOException {
        checkInstance();
        return instance.uploadCore(file, "documents/");
    }

    /**
     * 上传语音文件
     */
    public static String uploadVoice(MultipartFile file) throws IOException {
        checkInstance();
        return instance.uploadCore(file, "voices/");
    }

    /**
     * 上传文件到默认目录 files/
     */
    public static String uploadFile(MultipartFile file) throws IOException {
        checkInstance();
        return instance.uploadCore(file, "files/");
    }

    /**
     * 上传文件到指定目录
     */
    public static String uploadFile(MultipartFile file, String directory) throws IOException {
        checkInstance();
        if (!directory.endsWith("/")) {
            directory += "/";
        }
        return instance.uploadCore(file, directory);
    }

    /**
     * 通过 InputStream 上传文件（完整版：包含 contentLength）
     *
     * @param inputStream 输入流
     * @param originalFilename 原始文件名（用于提取后缀）
     * @param directory 目标目录
     * @param contentType MIME 类型（可为空，默认 application/octet-stream）
     * @param contentLength 文件大小（字节）
     * @return 上传后的完整 URL
     */
    public static String uploadFile(InputStream inputStream, String originalFilename,
                                    String directory, String contentType,
                                    long contentLength) throws IOException {
        checkInstance();

        if (inputStream == null) {
            throw new IOException("输入流不能为空");
        }
        if (StringUtils.isBlank(originalFilename)) {
            throw new IOException("原始文件名不能为空");
        }
        if (contentLength <= 0) {
            throw new IOException("文件大小必须大于 0");
        }
        if (!directory.endsWith("/")) {
            directory += "/";
        }

        String suffix = originalFilename.contains(".")
                ? originalFilename.substring(originalFilename.lastIndexOf("."))
                : "";
        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
        String objectName = directory + uuid + suffix;

        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentLength(contentLength);
        if (StringUtils.isNotBlank(contentType)) {
            metadata.setContentType(contentType);
        } else {
            metadata.setContentType("application/octet-stream");
        }

        instance.ossClient.putObject(instance.bucketName, objectName, inputStream, metadata);

        return instance.urlPrefix + objectName;
    }

    /**
     * 通过 InputStream 上传文件（简化版：不指定 contentLength，适合小文件）
     * ⚠️ 警告：此方法会将整个流读入内存以计算大小，不适合大文件
     */
    public static String uploadFile(InputStream inputStream, String originalFilename,
                                    String directory, String contentType) throws IOException {
        checkInstance();

        if (inputStream == null) {
            throw new IOException("输入流不能为空");
        }

        // 读取流到内存以计算大小（不推荐用于大文件）
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int len;
        while ((len = inputStream.read(buffer)) != -1) {
            baos.write(buffer, 0, len);
        }
        byte[] data = baos.toByteArray();

        // 使用完整版方法上传
        try (InputStream byteInputStream = new java.io.ByteArrayInputStream(data)) {
            return uploadFile(byteInputStream, originalFilename, directory, contentType, data.length);
        }
    }

    // ==================== 从 URL 操作文件 ====================

    /**
     * 从 OSS URL 中提取 objectName（内部私有方法）
     */
    private static String extractObjectName(String url) {
        checkInstance();
        if (StringUtils.isBlank(url) || !url.startsWith(instance.urlPrefix)) {
            throw new IllegalArgumentException("无效的 OSS URL，必须以配置的 url-prefix 开头: " + url);
        }
        return url.substring(instance.urlPrefix.length());
    }

    /**
     * 从 URL 获取文件名（即 objectName 的最后一部分，例如：uuid.jpg）
     */
    public static String getFileName(String url) {
        String objectName = extractObjectName(url);
        return objectName.substring(objectName.lastIndexOf("/") + 1);
    }

    /**
     * 从 URL 获取完整的文件信息 Map（包括文件名、objectKey、大小、ContentType、最后修改时间等）
     */
    public static Map<String, Object> getFileInfo(String url) {
        checkInstance();
        String objectName = extractObjectName(url);
        String fileName = objectName.substring(objectName.lastIndexOf("/") + 1);

        ObjectMetadata metadata = instance.ossClient.getObjectMetadata(instance.bucketName, objectName);

        Map<String, Object> info = new HashMap<>();
        info.put("fileName", fileName);                      // 显示文件名（UUID + 后缀）
        info.put("objectName", objectName);                  // 完整 objectKey（含目录）
        info.put("size", metadata.getContentLength());       // 文件大小（字节）
        info.put("contentType", metadata.getContentType());  // MIME 类型
        info.put("lastModified", metadata.getLastModified()); // 最后修改时间（Date）

        return info;
    }

    /**
     * 从 URL 下载文件，返回 OSSObject
     * ⚠️ 重要：调用方必须关闭返回的 OSSObject（推荐使用 try-with-resources）
     *
     * 使用示例：
     * try (OSSObject ossObject = AliyunOssUtil.downloadFile(url);
     *      InputStream inputStream = ossObject.getObjectContent()) {
     *     // 处理 inputStream
     * }
     */
    public static OSSObject downloadFile(String url) throws IOException {
        checkInstance();
        String objectName = extractObjectName(url);
        return instance.ossClient.getObject(instance.bucketName, objectName);
    }

    /**
     * 从 URL 下载文件，返回 byte[]（适合小文件，建议 < 50MB，避免 OOM）
     */
    public static byte[] downloadFileAsBytes(String url) throws IOException {
        // 使用 try-with-resources 自动关闭 OSSObject 和 InputStream
        try (OSSObject ossObject = downloadFile(url);
             InputStream inputStream = ossObject.getObjectContent();
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[8192];
            int len;
            while ((len = inputStream.read(buffer)) != -1) {
                baos.write(buffer, 0, len);
            }
            return baos.toByteArray();
        }
    }

    /**
     * 删除 OSS 文件（通过 URL）
     */
    public static void deleteFile(String url) {
        checkInstance();
        String objectName = extractObjectName(url);
        instance.ossClient.deleteObject(instance.bucketName, objectName);
    }

    /**
     * 检查文件是否存在（通过 URL）
     */
    public static boolean fileExists(String url) {
        checkInstance();
        try {
            String objectName = extractObjectName(url);
            return instance.ossClient.doesObjectExist(instance.bucketName, objectName);
        } catch (Exception e) {
            return false;
        }
    }

    /** 静态方法调用前的安全检查 */
    private static void checkInstance() {
        if (instance == null) {
            throw new IllegalStateException("AliyunOssUtil 未初始化，请确保 Spring 容器已启动并注入了该 Bean");
        }
    }
}