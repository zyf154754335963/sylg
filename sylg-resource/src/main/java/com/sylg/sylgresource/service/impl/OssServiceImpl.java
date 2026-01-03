package com.sylg.sylgresource.service.impl;

import com.sylg.sylgresource.service.OssService;
import com.sylg.sylgresource.utils.AliyunOssUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Slf4j
@Service
public class OssServiceImpl implements OssService {

    // ==================== 1. 对接 Util 的分类上传 ====================

    @Override
    public String uploadImage(MultipartFile file) throws IOException {
        log.info("接收到图片上传请求: {}", file.getOriginalFilename());
        return AliyunOssUtil.uploadImage(file);
    }

    @Override
    public String uploadVideo(MultipartFile file) throws IOException {
        log.info("接收到视频上传请求: {}", file.getOriginalFilename());
        return AliyunOssUtil.uploadVideo(file);
    }

    @Override
    public String uploadVoice(MultipartFile file) throws IOException {
        log.info("接收到音频上传请求: {}", file.getOriginalFilename());
        return AliyunOssUtil.uploadVoice(file);
    }

    @Override
    public String uploadDocument(MultipartFile file) throws IOException {
        log.info("接收到文档上传请求: {}", file.getOriginalFilename());
        return AliyunOssUtil.uploadDocument(file);
    }

    @Override
    public String uploadChatHistory(MultipartFile file) throws IOException {
        log.info("接收到聊天记录上传请求: {}", file.getOriginalFilename());
        return AliyunOssUtil.uploadChatHistory(file);
    }

    @Override
    public String uploadCommonFile(MultipartFile file) throws IOException {
        log.info("接收到普通文件上传请求: {}", file.getOriginalFilename());
        return AliyunOssUtil.uploadFile(file);
    }

    // ==================== 2. 管理与下载 ====================

    @Override
    public boolean deleteFile(String fileUrl) {
        log.warn("接收到文件删除请求: {}", fileUrl);
        return AliyunOssUtil.deleteFile(fileUrl);
    }

    @Override
    public Map<String, Object> getFileInfo(String fileUrl) {
        return AliyunOssUtil.getFileInfo(fileUrl);
    }

    @Override
    public String getPresignedUrl(String fileUrl) {
        log.info("请求生成签名URL: {}", fileUrl);
        // 默认有效期 3600 秒 (1小时)
        return AliyunOssUtil.generatePresignedUrl(fileUrl, 3600);
    }

    @Override
    public byte[] getFileBytes(String fileUrl) throws IOException {
        log.info("内部服务请求下载文件流: {}", fileUrl);
        return AliyunOssUtil.downloadFileAsBytes(fileUrl);
    }

    @Override
    public void download(String fileUrl, HttpServletResponse response, boolean isPreview) throws IOException {
        log.info("接收到文件{}请求: {}", isPreview ? "预览" : "下载", fileUrl);
        AliyunOssUtil.downloadToResponse(fileUrl, response, isPreview);
    }
}