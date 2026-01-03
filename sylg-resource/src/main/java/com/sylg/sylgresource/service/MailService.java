package com.sylg.sylgresource.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 邮件服务接口
 * 用于发送纯文本或 HTML 格式的邮件
 */
@Tag(name = "Mail 邮件服务", description = "提供系统邮件发送功能")
public interface MailService {

    /**
     * 发送纯文本邮件
     *
     * @param to 收件人邮箱
     * @param subject 邮件主题
     * @param content 邮件正文内容
     */
    @Operation(summary = "发送纯文本邮件", description = "发送不带附件的普通文本邮件")
    void sendSimpleMail(
            @Parameter(description = "收件人邮箱", required = true) String to,
            @Parameter(description = "邮件主题", required = true) String subject,
            @Parameter(description = "邮件正文", required = true) String content
    );

    /**
     * 发送 HTML 格式邮件（支持附件）
     *
     * @param to 收件人邮箱
     * @param subject 邮件主题
     * @param htmlContent HTML 格式的正文内容
     * @param attachmentPath 附件的绝对路径或 ClassPath 路径（可选，传 null 则不发送附件）
     */
    @Operation(summary = "发送HTML邮件", description = "发送支持 HTML 渲染的邮件，可选择性携带本地附件")
    void sendHtmlMail(
            @Parameter(description = "收件人邮箱", required = true) String to,
            @Parameter(description = "邮件主题", required = true) String subject,
            @Parameter(description = "HTML内容", required = true) String htmlContent,
            @Parameter(description = "附件路径(可选)", required = false) String attachmentPath
    );
}