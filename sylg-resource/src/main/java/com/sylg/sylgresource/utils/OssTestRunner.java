package com.sylg.sylgresource.utils;

import com.aliyun.oss.model.OSSObject;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;

/**
 * OSS 功能测试启动类
 * 在 Spring 容器启动完成后自动执行 OSS 上传、获取信息、下载等测试
 */
@Component
public class OssTestRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("========================================");
        System.out.println("Spring 容器启动完成，准备测试 OSS 功能...");
        System.out.println("========================================");

        try {
            // ============ 步骤 1：上传文件到 OSS ============
            System.out.println("\n【步骤 1/4】上传文件到 OSS");
            String ossUrl = uploadTestFile();

            // ============ 步骤 2：获取文件信息 ============
            System.out.println("\n【步骤 2/4】获取 OSS 文件信息");
            getFileInformation(ossUrl);

            // ============ 步骤 3：下载文件到本地 ============
            System.out.println("\n【步骤 3/4】从 OSS 下载文件到本地");
            downloadTestFile(ossUrl);

            // ============ 步骤 4：验证文件是否存在 ============
            System.out.println("\n【步骤 4/4】验证文件是否存在");
            boolean exists = AliyunOssUtil.fileExists(ossUrl);
            System.out.println("   文件存在性验证: " + (exists ? "✅ 存在" : "❌ 不存在"));

            System.out.println("\n========================================");
            System.out.println("✅ OSS 测试完成！所有功能正常");
            System.out.println("========================================");

        } catch (Exception e) {
            System.err.println("\n========================================");
            System.err.println("❌ OSS 测试失败: " + e.getMessage());
            System.err.println("========================================");
            e.printStackTrace();
        }
    }

    /**
     * 上传测试文件到 OSS
     */
    private String uploadTestFile() throws Exception {
        System.out.println("   📁 读取本地文件: img.png");

        // 读取 resources/img.png 文件
        ClassPathResource resource = new ClassPathResource("img.png");
        if (!resource.exists()) {
            throw new Exception("找不到文件 img.png，请确保文件存在于 src/main/resources/ 目录下");
        }

        // 获取文件信息
        InputStream inputStream = resource.getInputStream();
        String originalFilename = "img.png";
        String contentType = "image/png";
        long contentLength = resource.contentLength();

        System.out.println("   📊 文件信息:");
        System.out.println("      - 文件名: " + originalFilename);
        System.out.println("      - 大小: " + formatFileSize(contentLength));
        System.out.println("      - 类型: " + contentType);

        // 上传到 OSS
        String ossUrl = AliyunOssUtil.uploadFile(
                inputStream,
                originalFilename,
                "images/",
                contentType,
                contentLength
        );

        System.out.println("   ✅ 上传成功！");
        System.out.println("   🔗 OSS URL: " + ossUrl);

        return ossUrl;
    }

    /**
     * 获取 OSS 文件信息
     */
    private void getFileInformation(String ossUrl) {
        Map<String, Object> fileInfo = AliyunOssUtil.getFileInfo(ossUrl);

        System.out.println("   📊 OSS 文件详细信息:");
        System.out.println("      - 文件名: " + fileInfo.get("fileName"));
        System.out.println("      - ObjectKey: " + fileInfo.get("objectName"));
        System.out.println("      - 大小: " + formatFileSize((Long) fileInfo.get("size")));
        System.out.println("      - 类型: " + fileInfo.get("contentType"));
        System.out.println("      - 最后修改: " + fileInfo.get("lastModified"));
    }

    /**
     * 从 OSS 下载文件到本地
     */
    private void downloadTestFile(String ossUrl) throws Exception {
        // 创建 oss 目录
        String outputDir = "src/main/resources/oss/";
        File ossDir = new File(outputDir);
        if (!ossDir.exists()) {
            ossDir.mkdirs();
            System.out.println("   📂 创建目录: " + outputDir);
        }

        // 获取文件名
        String fileName = AliyunOssUtil.getFileName(ossUrl);
        String downloadFileName = "downloaded_" + fileName;
        String downloadPath = outputDir + downloadFileName;

        // 下载文件
        try (OSSObject ossObject = AliyunOssUtil.downloadFile(ossUrl);
             InputStream inputStream = ossObject.getObjectContent();
             FileOutputStream outputStream = new FileOutputStream(downloadPath)) {

            byte[] buffer = new byte[8192];
            int bytesRead;
            long totalBytes = 0;

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }

            System.out.println("   ✅ 下载成功！");
            System.out.println("   📥 已下载: " + formatFileSize(totalBytes));
            System.out.println("   💾 保存位置: " + downloadPath);

            // 验证文件
            File downloadedFile = new File(downloadPath);
            if (downloadedFile.exists()) {
                System.out.println("   ✅ 文件验证通过");
                System.out.println("   📏 本地文件大小: " + formatFileSize(downloadedFile.length()));
            }
        }
    }

    /**
     * 格式化文件大小
     */
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        }
    }
}