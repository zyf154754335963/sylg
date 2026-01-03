package com.sylg.sylgcommon.feign;

import com.sylg.sylgcommon.Result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * 资源服务 Feign 客户端
 * 对应服务: sylg-resource (端口 8087)
 * 包含: 邮件发送、短信验证、OSS文件上传管理、文件流获取

 */
@FeignClient(name = "sylg-resource", contextId = "sylgResourceClient")
public interface SylgResourceClient {

    // ===========================================================================================
    // =                                      1. 短信服务 (SMS)                                  =
    // ===========================================================================================

    /**
     * 发送短信验证码
     *
     * @param phoneNumber 手机号码
     * @return 阿里云短信业务ID (BizId)
     */
    @PostMapping("/sms/send")
    Result<String> sendSmsVerifyCode(@RequestParam("phoneNumber") String phoneNumber);

    /**
     * 校验短信验证码
     * <p>常用于 auth 服务登录/注册时的验证</p>
     *
     * @param phoneNumber 手机号码
     * @param code        用户输入的4位验证码
     * @return 校验结果 (true: 通过, false: 失败)
     */
    @PostMapping("/sms/check")
    Result<Boolean> checkSmsVerifyCode(@RequestParam("phoneNumber") String phoneNumber,
                                       @RequestParam("code") String code);

    // ===========================================================================================
    // =                                      2. 邮件服务 (Mail)                                 =
    // ===========================================================================================

    /**
     * 发送注册验证码 (HTML美化版)
     *
     * @param to   收件人邮箱
     * @param code 6位验证码
     */
    @PostMapping("/mail/send/register-code")
    Result<Void> sendRegisterMailCode(@RequestParam("to") String to,
                                      @RequestParam("code") String code);

    /**
     * 发送纯文本邮件
     *
     * @param to      收件人
     * @param subject 主题
     * @param content 正文内容
     */
    @PostMapping("/mail/send/simple")
    Result<Void> sendSimpleMail(@RequestParam("to") String to,
                                @RequestParam("subject") String subject,
                                @RequestParam("content") String content);

    /**
     * 发送HTML邮件 (可带附件)
     *
     * @param to             收件人
     * @param subject        主题
     * @param htmlContent    HTML内容
     * @param attachmentPath 附件绝对路径 (可选，无附件传 null)
     */
    @PostMapping("/mail/send/html")
    Result<Void> sendHtmlMail(@RequestParam("to") String to,
                              @RequestParam("subject") String subject,
                              @RequestParam("htmlContent") String htmlContent,
                              @RequestParam(value = "attachmentPath", required = false) String attachmentPath);

    // ===========================================================================================
    // =                                      3. OSS 文件上传 (Upload)                            =
    // ===========================================================================================

    /* * 注意：Feign 上传文件必须满足以下条件：
     * 1. consumes = MediaType.MULTIPART_FORM_DATA_VALUE
     * 2. 参数使用 @RequestPart("file") 而非 @RequestParam
     */

    /**
     * 上传图片 (归档至 images/)
     *
     * @param file 图片文件
     * @return 文件的 OSS 完整 URL
     */
    @PostMapping(value = "/oss/upload/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<String> uploadImage(@RequestPart("file") MultipartFile file);

    /**
     * 上传视频 (归档至 videos/)
     *
     * @param file 视频文件
     * @return 文件的 OSS 完整 URL
     */
    @PostMapping(value = "/oss/upload/video", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<String> uploadVideo(@RequestPart("file") MultipartFile file);

    /**
     * 上传语音/音频 (归档至 voices/)
     *
     * @param file 音频文件
     * @return 文件的 OSS 完整 URL
     */
    @PostMapping(value = "/oss/upload/voice", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<String> uploadVoice(@RequestPart("file") MultipartFile file);

    /**
     * 上传文档 (归档至 documents/)
     *
     * @param file 文档文件
     * @return 文件的 OSS 完整 URL
     */
    @PostMapping(value = "/oss/upload/doc", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<String> uploadDoc(@RequestPart("file") MultipartFile file);

    /**
     * 上传聊天记录备份 (归档至 chatHistory/)
     *
     * @param file 聊天记录文件
     * @return 文件的 OSS 完整 URL
     */
    @PostMapping(value = "/oss/upload/chat", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<String> uploadChatHistory(@RequestPart("file") MultipartFile file);

    /**
     * 上传通用文件 (归档至 files/)
     *
     * @param file 通用文件
     * @return 文件的 OSS 完整 URL
     */
    @PostMapping(value = "/oss/upload/common", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<String> uploadCommonFile(@RequestPart("file") MultipartFile file);

    // ===========================================================================================
    // =                                      4. OSS 管理与下载 (Manage & Download)               =
    // ===========================================================================================

    /**
     * 删除文件
     *
     * @param fileUrl 文件完整 URL
     * @return 是否删除成功
     */
    @DeleteMapping("/oss/delete")
    Result<Boolean> deleteFile(@RequestParam("fileUrl") String fileUrl);

    /**
     * 获取文件元信息
     *
     * @param fileUrl 文件完整 URL
     * @return 包含 size, type, lastModified 等信息的 Map
     */
    @GetMapping("/oss/info")
    Result<Map<String, Object>> getFileInfo(@RequestParam("fileUrl") String fileUrl);

    /**
     * 【前端使用】获取文件临时授权 URL (签名URL)
     * <p>场景：前端需要让用户直接下载文件，为了节省后端带宽，调用此接口获取一个
     * 直接指向阿里云 OSS 的临时链接，前端拿着链接去下载。</p>
     *
     * @param fileUrl 文件的原始 OSS URL
     * @return 带有签名的临时访问 URL (默认1小时有效)
     */
    @GetMapping("/oss/url")
    Result<String> getDownloadUrl(@RequestParam("fileUrl") String fileUrl);

    /**
     * 【后端内部使用】获取文件二进制流
     * <p>场景：微服务内部需要读取文件内容进行处理。</p>
     * <p>例如：sylg-ai 服务需要读取 sylg-resource 中的 PDF 文档进行 RAG 解析。</p>
     * <p>注意：仅适用于 50MB 以下文件，大文件请使用 URL 方式自行下载。</p>
     *
     * @param fileUrl 文件的原始 OSS URL
     * @return 文件字节流封装
     */
    @GetMapping("/oss/internal/file")
    ResponseEntity<byte[]> getFileInternal(@RequestParam("fileUrl") String fileUrl);
}