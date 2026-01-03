package com.sylg.sylgresource.utils;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.GeneratePresignedUrlRequest;
import com.aliyun.oss.model.OSSObject;
import com.aliyun.oss.model.ObjectMetadata;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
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
    private static AliyunOssUtil instance;

    // 定义大文件阈值：50MB。超过此大小不建议转为 byte[]
    private static final long LARGE_FILE_THRESHOLD = 50 * 1024 * 1024;

    @PostConstruct
    public void init() {
        ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        instance = this;
    }

    @PreDestroy
    public void destroy() {
        if (ossClient != null) ossClient.shutdown();
    }

    private static void checkInstance() {
        if (instance == null) throw new IllegalStateException("AliyunOssUtil 未初始化");
    }

    // ==================== 0. 核心上传逻辑（私有） ====================

    /**
     * 核心上传方法
     */
    private String uploadCore(InputStream inputStream, String originalFilename, String directory, String contentType, long size) throws IOException {
        if (inputStream == null) {
            throw new IOException("输入流不能为空");
        }

        // 1. 路径处理
        String datePath = DateFormatUtils.format(new Date(), "yyyy/MM/dd");
        // 确保目录以 / 结尾，且不以 / 开头（避免 creating //images）
        if (directory.startsWith("/")) directory = directory.substring(1);
        if (!directory.endsWith("/")) directory = directory + "/";

        // 2. 文件名处理
        String suffix = (originalFilename != null && originalFilename.contains("."))
                ? originalFilename.substring(originalFilename.lastIndexOf("."))
                : "";
        String fileName = UUID.randomUUID().toString().replace("-", "") + suffix;
        String objectName = directory + datePath + "/" + fileName;

        // 3. 元数据处理
        ObjectMetadata metadata = new ObjectMetadata();
        if (size > 0) metadata.setContentLength(size); // 必须设置长度，否则大文件可能会由 OSS SDK 缓存到内存导致 OOM
        if (StringUtils.isNotBlank(contentType)) {
            metadata.setContentType(contentType);
        } else {
            metadata.setContentType("application/octet-stream");
        }

        // 4. 上传
        try {
            ossClient.putObject(bucketName, objectName, inputStream, metadata);
            log.info("OSS上传成功: {}", objectName);
            return urlPrefix + objectName;
        } catch (Exception e) {
            log.error("OSS上传失败: {}", objectName, e);
            throw new IOException("OSS上传失败", e);
        } finally {
            // 确保流被关闭
            try {
                inputStream.close();
            } catch (IOException ignored) {}
        }
    }

    /**
     * MultipartFile 通用上传代理
     */
    private static String uploadMultipartFile(MultipartFile file, String directory) throws IOException {
        checkInstance();
        if (file == null || file.isEmpty()) {
            throw new IOException("上传文件不能为空");
        }
        return instance.uploadCore(
                file.getInputStream(),
                file.getOriginalFilename(),
                directory,
                file.getContentType(),
                file.getSize()
        );
    }

    private static String extractObjectName(String url) {
        if (StringUtils.isBlank(url)) throw new IllegalArgumentException("URL不能为空");
        return url.startsWith(instance.urlPrefix) ? url.substring(instance.urlPrefix.length()) : url;
    }

    // ==================== 1. 业务分类上传方法 ====================

    /**
     * 上传图片 (保存到 images/yyyy/MM/dd/)
     */
    public static String uploadImage(MultipartFile file) throws IOException {
        return uploadMultipartFile(file, "images/");
    }

    /**
     * 上传文档 (保存到 documents/yyyy/MM/dd/)
     */
    public static String uploadDocument(MultipartFile file) throws IOException {
        return uploadMultipartFile(file, "documents/");
    }

    /**
     * 上传视频 (保存到 videos/yyyy/MM/dd/)
     */
    public static String uploadVideo(MultipartFile file) throws IOException {
        return uploadMultipartFile(file, "videos/");
    }

    /**
     * 上传音频 (保存到 voices/yyyy/MM/dd/)
     */
    public static String uploadVoice(MultipartFile file) throws IOException {
        return uploadMultipartFile(file, "voices/");
    }

    /**
     * 上传聊天记录 (保存到 chatHistory/yyyy/MM/dd/)
     */
    public static String uploadChatHistory(MultipartFile file) throws IOException {
        return uploadMultipartFile(file, "chatHistory/");
    }

    /**
     * 通用文件上传 (保存到 files/yyyy/MM/dd/)
     */
    public static String uploadFile(MultipartFile file) throws IOException {
        return uploadMultipartFile(file, "files/");
    }

    /**
     * 指定目录上传
     */
    public static String uploadFile(MultipartFile file, String directory) throws IOException {
        return uploadMultipartFile(file, directory);
    }

    /**
     * 【高级】纯流式上传
     * 适用于后端动态生成文件（如Excel导出）、网络转发等场景，无需产生 MultipartFile 对象
     */
    public static String uploadInputStream(InputStream inputStream, String originalFilename, String directory) throws IOException {
        checkInstance();
        return instance.uploadCore(inputStream, originalFilename, directory, null, -1);
    }

    // ==================== 2. 删除文件 ====================

    public static boolean deleteFile(String url) {
        checkInstance();
        String objectName = extractObjectName(url);
        try {
            boolean exists = instance.ossClient.doesObjectExist(instance.bucketName, objectName);
            if (!exists) {
                log.warn("文件不存在，跳过删除: {}", objectName);
                return true;
            }
            instance.ossClient.deleteObject(instance.bucketName, objectName);
            log.info("文件已删除: {}", objectName);
            return true;
        } catch (Exception e) {
            log.error("删除文件异常: {}", url, e);
            return false;
        }
    }

    // ==================== 3. 下载与信息获取 ====================

    /**
     * 获取文件元信息（不下载文件内容）
     * 用于前端需要显示文件大小、类型或最后修改时间时调用
     */
    public static Map<String, Object> getFileInfo(String url) {
        checkInstance();
        String objectName = extractObjectName(url);
        try {
            ObjectMetadata metadata = instance.ossClient.getObjectMetadata(instance.bucketName, objectName);
            Map<String, Object> info = new HashMap<>();
            String fileName = objectName.substring(objectName.lastIndexOf("/") + 1);

            info.put("fileName", fileName);
            info.put("size", metadata.getContentLength()); // 字节
            info.put("contentType", metadata.getContentType());
            info.put("lastModified", metadata.getLastModified());
            info.put("eTag", metadata.getETag());
            return info;
        } catch (Exception e) {
            log.error("获取文件元信息失败: {}", url, e);
            return null;
        }
    }

    /**
     * 【新增】生成签名 URL (供前端直接下载)
     * @param url 文件完整 URL 或 ObjectName
     * @param expireSeconds 过期时间(秒)
     * @return 带签名的临时 URL
     */
    public static String generatePresignedUrl(String url, int expireSeconds) {
        checkInstance();
        String objectName = extractObjectName(url);
        Date expiration = new Date(System.currentTimeMillis() + expireSeconds * 1000L);
        GeneratePresignedUrlRequest request = new GeneratePresignedUrlRequest(instance.bucketName, objectName);
        request.setExpiration(expiration);

        URL signedUrl = instance.ossClient.generatePresignedUrl(request);
        return signedUrl.toString();
    }

    /**
     * 【内部调用】获取文件字节流
     * 注意：仅用于微服务内部小文件传输 (<50MB)
     */
    public static byte[] downloadFileAsBytes(String url) throws IOException {
        checkInstance();
        String objectName = extractObjectName(url);
        ObjectMetadata metadata = instance.ossClient.getObjectMetadata(instance.bucketName, objectName);

        if (metadata.getContentLength() > LARGE_FILE_THRESHOLD) {
            throw new IOException("文件过大(>50MB)，禁止加载到内存，请使用 PresignedUrl 方式下载");
        }

        try (OSSObject ossObject = instance.ossClient.getObject(instance.bucketName, objectName);
             InputStream is = ossObject.getObjectContent();
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            StreamUtils.copy(is, baos);
            return baos.toByteArray();
        }
    }

    /**
     * 流式下载到 Response (适用于浏览器直接请求后端接口)
     */
    public static void downloadToResponse(String url, HttpServletResponse response, boolean isPreview) throws IOException {
        checkInstance();
        String objectName = extractObjectName(url);
        OSSObject ossObject = instance.ossClient.getObject(instance.bucketName, objectName);

        try (InputStream inputStream = new BufferedInputStream(ossObject.getObjectContent());
             OutputStream outputStream = response.getOutputStream()) {

            ObjectMetadata metadata = ossObject.getObjectMetadata();
            String fileName = objectName.substring(objectName.lastIndexOf("/") + 1);
            String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replaceAll("\\+", "%20");

            response.reset();
            response.setContentType(metadata.getContentType());
            response.setContentLengthLong(metadata.getContentLength());

            String dispositionType = isPreview ? "inline" : "attachment";
            response.setHeader("Content-Disposition", dispositionType + "; filename*=UTF-8''" + encodedFileName);
            response.setHeader("Accept-Ranges", "bytes");

            StreamUtils.copy(inputStream, outputStream);
            outputStream.flush();
        } catch (Exception e) {
            log.error("下载流传输失败: {}", url, e);
            throw new IOException("下载失败", e);
        }
    }
}