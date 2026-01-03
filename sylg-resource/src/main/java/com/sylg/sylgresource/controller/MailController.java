package com.sylg.sylgresource.controller;

import com.sylg.sylgcommon.Result.Result;
import com.sylg.sylgcommon.Result.ResultCode;
import com.sylg.sylgresource.service.MailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "02. 邮件服务", description = "提供系统邮件发送功能")
@RestController
@RequestMapping("/mail")
@RequiredArgsConstructor
public class MailController {

    private final MailService mailService;

    @Operation(summary = "发送注册验证码", description = "发送包含6位验证码的美化HTML邮件")
    @PostMapping("/send/register-code")
    public Result<Void> sendRegisterCode(
            @Parameter(description = "收件人邮箱", required = true) @RequestParam String to,
            @Parameter(description = "6位验证码", required = true) @RequestParam String code) {

        String subject = "【思语流光】欢迎注册 - 您的验证码";
        // 获取美化后的HTML内容
        String htmlContent = getRegisterHtmlTemplate(code);

        try {
            mailService.sendHtmlMail(to, subject, htmlContent, null);
            return Result.success();
        } catch (Exception e) {
            return Result.error(ResultCode.MAIL_SEND_FAIL);
        }
    }

    @Operation(summary = "发送纯文本邮件", description = "发送普通文本邮件")
    @PostMapping("/send/simple")
    public Result<Void> sendSimpleMail(
            @Parameter(description = "收件人", required = true) @RequestParam String to,
            @Parameter(description = "主题", required = true) @RequestParam String subject,
            @Parameter(description = "内容", required = true) @RequestParam String content) {
        try {
            mailService.sendSimpleMail(to, subject, content);
            return Result.success();
        } catch (Exception e) {
            return Result.error(ResultCode.MAIL_SEND_FAIL);
        }
    }

    @Operation(summary = "发送HTML邮件(带附件)", description = "发送HTML邮件，可指定本地附件路径")
    @PostMapping("/send/html")
    public Result<Void> sendHtmlMail(
            @Parameter(description = "收件人", required = true) @RequestParam String to,
            @Parameter(description = "主题", required = true) @RequestParam String subject,
            @Parameter(description = "HTML内容", required = true) @RequestParam String htmlContent,
            @Parameter(description = "附件绝对路径(可选)") @RequestParam(required = false) String attachmentPath) {
        try {
            mailService.sendHtmlMail(to, subject, htmlContent, attachmentPath);
            return Result.success();
        } catch (Exception e) {
            return Result.error(ResultCode.MAIL_SEND_FAIL);
        }
    }

    /**
     * 构建美观的 注册验证码 HTML 模板
     */
    private String getRegisterHtmlTemplate(String code) {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="UTF-8">
                <style>
                    .container { max-width: 600px; margin: 0 auto; padding: 20px; font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif; border: 1px solid #e0e0e0; border-radius: 8px; background-color: #ffffff; }
                    .header { text-align: center; padding-bottom: 20px; border-bottom: 1px solid #eee; }
                    .logo { font-size: 24px; font-weight: bold; color: #333; letter-spacing: 2px; }
                    .content { padding: 30px 20px; text-align: center; }
                    .title { font-size: 20px; color: #333; margin-bottom: 10px; }
                    .desc { font-size: 14px; color: #666; line-height: 1.6; margin-bottom: 25px; }
                    .code-box { background-color: #f7f9fc; padding: 15px; border-radius: 6px; display: inline-block; margin: 0 auto; letter-spacing: 5px; font-size: 32px; font-weight: bold; color: #409EFF; border: 1px dashed #409EFF; }
                    .footer { margin-top: 30px; padding-top: 20px; border-top: 1px solid #eee; font-size: 12px; color: #999; text-align: center; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <div class="logo">思语流光 SYLG</div>
                    </div>
                    <div class="content">
                        <h2 class="title">欢迎注册</h2>
                        <p class="desc">您好！感谢您选择思语流光。<br>您正在进行邮箱验证，请在验证页面输入以下 6 位数字验证码：</p>
                        <div class="code-box">%s</div>
                        <p class="desc" style="margin-top: 25px; font-size: 12px;">验证码有效期为 5 分钟，请勿泄露给他人。</p>
                    </div>
                    <div class="footer">
                        <p>此邮件由系统自动发送，请勿回复。<br>如果这不是您的操作，请忽略此邮件。</p>
                        <p>&copy; 2026 SYLG Resource Team</p>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(code);
    }
}