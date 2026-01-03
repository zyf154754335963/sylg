package com.sylg.sylgresource.service.impl;

import com.sylg.sylgresource.service.MailService;
import com.sylg.sylgresource.utils.MailUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MailServiceImpl implements MailService {

    @Override
    public void sendSimpleMail(String to, String subject, String content) {
        log.info("准备发送普通文本邮件 -> To: {}, Subject: {}", to, subject);
        // MailUtil 使用静态方法，直接调用
        MailUtil.sendSimpleMail(to, subject, content);
    }

    @Override
    public void sendHtmlMail(String to, String subject, String htmlContent, String attachmentPath) {
        log.info("准备发送HTML邮件 -> To: {}, Subject: {}, 附件路径: {}", to, subject, attachmentPath);
        // MailUtil 使用静态方法，直接调用
        MailUtil.sendHtmlMail(to, subject, htmlContent, attachmentPath);
    }
}