package com.sylg.sylgresource.controller;

import com.sylg.sylgcommon.Result.Result;
import com.sylg.sylgcommon.Result.ResultCode;
import com.sylg.sylgresource.service.OssService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Tag(name = "03. OSS文件服务", description = "提供各类文件的分类上传与下载管理")
@RestController
@RequestMapping("/oss")
@RequiredArgsConstructor
public class OssController {

    private final OssService ossService;

    // ==================== 1. 分类上传接口 ====================

    @Operation(summary = "上传图片", description = "上传图片文件，自动归档至 images 目录")
    @PostMapping(value = "/upload/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<String> uploadImage(
            @Parameter(description = "图片文件", required = true) @RequestPart("file") MultipartFile file) {
        if (file.isEmpty()) return Result.error(ResultCode.FILE_EMPTY);
        try {
            String url = ossService.uploadImage(file);
            return Result.success(url);
        } catch (IOException e) {
            return Result.error(ResultCode.FILE_UPLOAD_FAIL);
        }
    }

    @Operation(summary = "上传视频", description = "上传视频文件，自动归档至 videos 目录")
    @PostMapping(value = "/upload/video", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<String> uploadVideo(
            @Parameter(description = "视频文件", required = true) @RequestPart("file") MultipartFile file) {
        if (file.isEmpty()) return Result.error(ResultCode.FILE_EMPTY);
        try {
            String url = ossService.uploadVideo(file);
            return Result.success(url);
        } catch (IOException e) {
            return Result.error(ResultCode.FILE_UPLOAD_FAIL);
        }
    }

    @Operation(summary = "上传语音/音频", description = "上传音频文件，自动归档至 voices 目录")
    @PostMapping(value = "/upload/voice", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<String> uploadVoice(
            @Parameter(description = "音频文件", required = true) @RequestPart("file") MultipartFile file) {
        if (file.isEmpty()) return Result.error(ResultCode.FILE_EMPTY);
        try {
            String url = ossService.uploadVoice(file);
            return Result.success(url);
        } catch (IOException e) {
            return Result.error(ResultCode.FILE_UPLOAD_FAIL);
        }
    }

    @Operation(summary = "上传文档", description = "上传普通文档，自动归档至 documents 目录")
    @PostMapping(value = "/upload/doc", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<String> uploadDoc(
            @Parameter(description = "文档文件", required = true) @RequestPart("file") MultipartFile file) {
        if (file.isEmpty()) return Result.error(ResultCode.FILE_EMPTY);
        try {
            String url = ossService.uploadDocument(file);
            return Result.success(url);
        } catch (IOException e) {
            return Result.error(ResultCode.FILE_UPLOAD_FAIL);
        }
    }

    @Operation(summary = "上传聊天记录文件", description = "上传聊天记录备份文件，归档至 chatHistory 目录")
    @PostMapping(value = "/upload/chat", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<String> uploadChatHistory(
            @Parameter(description = "聊天记录文件", required = true) @RequestPart("file") MultipartFile file) {
        if (file.isEmpty()) return Result.error(ResultCode.FILE_EMPTY);
        try {
            String url = ossService.uploadChatHistory(file);
            return Result.success(url);
        } catch (IOException e) {
            return Result.error(ResultCode.FILE_UPLOAD_FAIL);
        }
    }

    @Operation(summary = "上传普通文件", description = "上传通用文件，自动归档至 files 目录")
    @PostMapping(value = "/upload/common", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<String> uploadCommonFile(
            @Parameter(description = "普通文件", required = true) @RequestPart("file") MultipartFile file) {
        if (file.isEmpty()) return Result.error(ResultCode.FILE_EMPTY);
        try {
            String url = ossService.uploadCommonFile(file);
            return Result.success(url);
        } catch (IOException e) {
            return Result.error(ResultCode.FILE_UPLOAD_FAIL);
        }
    }

    // ==================== 2. 管理与信息接口 ====================

    @Operation(summary = "删除文件", description = "根据URL物理删除文件")
    @DeleteMapping("/delete")
    public Result<Boolean> deleteFile(
            @Parameter(description = "文件完整URL", required = true) @RequestParam String fileUrl) {
        boolean success = ossService.deleteFile(fileUrl);
        if (success) {
            return Result.success(true);
        } else {
            return Result.error(ResultCode.FILE_DELETE_FAIL);
        }
    }

    @Operation(summary = "获取文件信息", description = "获取文件大小、类型、修改时间")
    @GetMapping("/info")
    public Result<Map<String, Object>> getFileInfo(
            @Parameter(description = "文件完整URL", required = true) @RequestParam String fileUrl) {
        Map<String, Object> info = ossService.getFileInfo(fileUrl);
        if (info != null) {
            return Result.success(info);
        } else {
            return Result.error(ResultCode.FILE_NOT_FOUND);
        }
    }

    // ==================== 3. 下载/预览接口 ====================

    @Operation(summary = "获取安全下载链接", description = "返回一个有效期的OSS直连地址，供前端直接下载(推荐)")
    @GetMapping("/url")
    public Result<String> getDownloadUrl(
            @Parameter(description = "文件的OSS URL", required = true) @RequestParam String fileUrl) {
        String presignedUrl = ossService.getPresignedUrl(fileUrl);
        return Result.success(presignedUrl);
    }

    @Operation(summary = "内部获取文件流", description = "仅限微服务内部Feign调用，获取文件二进制流")
    @GetMapping("/internal/file")
    public ResponseEntity<byte[]> getFileInternal(
            @Parameter(description = "文件完整URL") @RequestParam String fileUrl) {
        try {
            byte[] fileBytes = ossService.getFileBytes(fileUrl);

            // 设置响应头，明确标识为二进制流
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE);

            return new ResponseEntity<>(fileBytes, headers, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "流式下载/预览(旧版)", description = "浏览器直接访问此接口进行下载或预览(流量经过后端，不推荐大文件使用)")
    @GetMapping("/download")
    public void download(
            @Parameter(description = "文件的OSS URL", required = true) @RequestParam String url,
            @Parameter(description = "是否预览(true:预览, false:下载)", required = false)
            @RequestParam(defaultValue = "false") boolean isPreview,
            HttpServletResponse response) {
        try {
            ossService.download(url, response, isPreview);
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}