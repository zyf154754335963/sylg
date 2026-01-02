package com.sylg.sylgresource.utils;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.annotation.PostConstruct; // 引入生命周期注解
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import java.io.File;

@Slf4j
@Component 
public class MailUtil {

    // 2. 静态变量保留，但在定义时不注入
    private static JavaMailSender javaMailSender;
    private static String fromEmail;

    // 3. 定义非静态的成员变量用于接收 Spring 注入
    @Autowired
    private JavaMailSender tempJavaMailSender;

    @Value("${spring.mail.username}")
    private String tempFromEmail;

    /**
     * 4. 关键步骤：使用 @PostConstruct 在 Spring 初始化该 Bean 后，
     *    将注入的实例值赋值给静态变量。
     */
    @PostConstruct
    public void init() {
        javaMailSender = this.tempJavaMailSender;
        fromEmail = this.tempFromEmail;
        log.info("MailUtil 初始化完成，发件人: {}", fromEmail);
    }


    /**
     * 发送纯文本邮件
     */
    public static void sendSimpleMail(String to, String subject, String content) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail); // 此时 fromEmail 已有值
            message.setTo(to);
            message.setSubject(subject);
            message.setText(content);
            javaMailSender.send(message); // 此时 javaMailSender 已有值
            log.info("纯文本邮件发送成功 -> 收件人: {}", to);
        } catch (Exception e) {
            log.error("纯文本邮件发送失败: ", e);
            throw new RuntimeException("邮件发送失败", e);
        }
    }

    /**
     * 发送 HTML 格式的邮件（支持附件）
     */
    public static void sendHtmlMail(String to, String subject, String htmlContent, String filePath) {
        if (javaMailSender == null) {
            throw new RuntimeException("MailUtil 尚未初始化");
        }

        MimeMessage message = javaMailSender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            // --- 修改开始 ---
            if (filePath != null && !filePath.isEmpty()) {
                // 1. 尝试作为文件系统资源读取 (支持绝对路径)
                FileSystemResource file = new FileSystemResource(new File(filePath));

                if (file.exists()) {
                    helper.addAttachment(file.getFilename(), file);
                    log.info("添加文件系统附件成功: {}", filePath);
                } else {
                    // 2. 如果文件系统找不到，尝试去 ClassPath (resources目录下) 找
                    // 注意：ClassPathResource 不需要写 "src/main/resources/"，直接写文件名即可
                    // 这里为了兼容你的传参，去掉可能的 "src/main/resources/" 前缀
                    String cleanPath = filePath.replace("src/main/resources/", "");
                    ClassPathResource resource = new ClassPathResource(cleanPath);

                    if (resource.exists()) {
                        helper.addAttachment(resource.getFilename(), resource);
                        log.info("添加ClassPath附件成功: {}", cleanPath);
                    } else {
                        // 3. 关键：增加错误日志，告诉你为什么没收到附件
                        log.error("附件文件不存在，跳过添加附件! 路径: {}", filePath);
                    }
                }
            }
            // --- 修改结束 ---

            javaMailSender.send(message);
            log.info("HTML邮件发送成功 -> 收件人: {}", to);
        } catch (MessagingException e) {
            log.error("HTML邮件发送失败: ", e);
            throw new RuntimeException("HTML邮件发送失败", e);
        }
    }

    public static void main(String[] args) {
        MailUtil.sendSimpleMail("2401284861@qq.com",
                "测试",
                "我是测试文档");
    }
    

    
}