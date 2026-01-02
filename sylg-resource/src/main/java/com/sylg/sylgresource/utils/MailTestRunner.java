package com.sylg.sylgresource.utils;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MailTestRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Spring 容器启动完成，准备发送邮件...");

        // 只有在这里调用，Spring 才是准备好的
        MailUtil.sendSimpleMail("2401284861@qq.com", "启动测试-文本", "项目启动-文字 发送测试");

        MailUtil.sendHtmlMail("2401284861@qq.com", "启动测试-HTML", "<h1>项目启动-HTML 发送测试</h1>", "img.png");
    }
}