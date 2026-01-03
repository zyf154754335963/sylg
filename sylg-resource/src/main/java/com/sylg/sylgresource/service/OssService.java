package com.sylg.sylgresource.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

/**
 * OSS 对象存储服务接口
 * 负责所有文件的上传、下载、预览与管理
 */
@Tag(name = "OSS 文件存储服务", description = "提供各类文件的分类上传与管理")
public interface OssService {

    // ==================== 1. 特定业务上传接口 ====================

    @Operation(summary = "上传图片", description = "上传图片文件，自动归档至 images 目录")
    String uploadImage(
            @Parameter(description = "图片文件", required = true) MultipartFile file
    ) throws IOException;

    @Operation(summary = "上传视频", description = "上传视频文件，自动归档至 videos 目录")
    String uploadVideo(
            @Parameter(description = "视频文件", required = true) MultipartFile file
    ) throws IOException;

    @Operation(summary = "上传语音/音频", description = "上传音频文件，自动归档至 voices 目录")
    String uploadVoice(
            @Parameter(description = "音频文件", required = true) MultipartFile file
    ) throws IOException;

    @Operation(summary = "上传文档", description = "上传办公文档，自动归档至 documents 目录")
    String uploadDocument(
            @Parameter(description = "文档文件", required = true) MultipartFile file
    ) throws IOException;

    @Operation(summary = "上传聊天记录", description = "上传聊天记录备份，自动归档至 chatHistory 目录")
    String uploadChatHistory(
            @Parameter(description = "聊天记录文件", required = true) MultipartFile file
    ) throws IOException;

    @Operation(summary = "上传普通文件", description = "上传通用文件，自动归档至 files 目录")
    String uploadCommonFile(
            @Parameter(description = "普通文件", required = true) MultipartFile file
    ) throws IOException;


    // ==================== 2. 管理与下载接口 ====================

    @Operation(summary = "删除文件", description = "根据文件 URL 从 OSS 中物理删除文件")
    boolean deleteFile(
            @Parameter(description = "文件URL", required = true) String fileUrl
    );

    @Operation(summary = "获取文件信息", description = "不下载文件，仅获取文件的大小、类型等元数据")
    Map<String, Object> getFileInfo(
            @Parameter(description = "文件URL", required = true) String fileUrl
    );

    @Operation(summary = "获取临时下载链接(签名URL)", description = "生成带有时效性的OSS直连地址，供前端直接下载(推荐)")
    String getPresignedUrl(
            @Parameter(description = "文件URL", required = true) String fileUrl
    );

    @Operation(summary = "获取文件字节流(内部调用)", description = "以字节数组形式返回文件内容，供微服务间调用(限50MB)")
    byte[] getFileBytes(
            @Parameter(description = "文件URL", required = true) String fileUrl
    ) throws IOException;

    @Operation(summary = "下载/预览文件(后端流式)", description = "将 OSS 文件流写入响应，支持在线预览或强制下载")
    void download(
            @Parameter(description = "文件URL", required = true) String fileUrl,
            @Parameter(hidden = true) HttpServletResponse response,
            @Parameter(description = "是否预览(true:预览, false:下载)", required = true) boolean isPreview
    ) throws IOException;
}