package com.sylg.sylgresource.utils;

import com.aliyun.dypnsapi20170525.Client;
import com.aliyun.dypnsapi20170525.models.*;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.models.RuntimeOptions;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 阿里云号码认证服务（短信验证码）工具类
 * 优化点：
 * 1. 改为 Spring Bean，客户端单例复用
 * 2. 配置通过 @Value 注入，支持外部配置
 * 3. 提取常量，避免硬编码重复
 * 4. 增加手机号码简单校验
 * 5. 更健壮的异常处理与响应判断
 */
@Component
@Slf4j
public class AliyunSmsUtil {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @Value("${aliyun.sms.access-key-id}")
    private String accessKeyId;

    @Value("${aliyun.sms.access-key-secret}")
    private String accessKeySecret;

    @Value("${aliyun.sms.sign-name}")
    private String signName;

    @Value("${aliyun.sms.template-code}")
    private String templateCode;

    @Value("${aliyun.sms.endpoint}")
    private String endpoint;

    // 可选：从配置注入有效时间和间隔
    private static final long VALID_TIME_SECONDS = 300L;  // 5分钟
    private static final long INTERVAL_SECONDS = 60L;    // 60秒限制

    // 注意：这里不能是 final，因为要在 init 方法里赋值
    private Client client;



    /**
     * 使用 @PostConstruct
     * Spring 会在填充完 @Value 属性后，自动调用这个方法
     */
    @PostConstruct
    public void init() {
        Config config = new Config()
                .setAccessKeyId(accessKeyId)
                .setAccessKeySecret(accessKeySecret)
                .setEndpoint(endpoint);
        try {
            this.client = new Client(config);
            log.info("阿里云短信客户端初始化成功");
        } catch (Exception e) {
            log.error("阿里云短信客户端初始化失败", e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送验证码
     *
     * @param phoneNumber 手机号（大陆手机号，须以1开头）
     * @return BizId（成功时返回），失败返回 null
     */
    public String sendVerifyCode(String phoneNumber) {
        if (!isValidPhone(phoneNumber)) {
            System.out.println("手机号格式错误: " + phoneNumber);
            return null;
        }

        try {
            Map<String, String> params = new HashMap<>();
            params.put("code", "##code##");  // 让阿里云自动生成随机验证码
            params.put("min", "5");          // 文案显示用
            String templateParam = OBJECT_MAPPER.writeValueAsString(params);

            SendSmsVerifyCodeRequest request = new SendSmsVerifyCodeRequest()
                    .setPhoneNumber(phoneNumber)
                    .setSignName(signName)
                    .setTemplateCode(templateCode)
                    .setTemplateParam(templateParam)
                    .setValidTime(VALID_TIME_SECONDS)
                    .setInterval(INTERVAL_SECONDS);

            SendSmsVerifyCodeResponse response = client.sendSmsVerifyCodeWithOptions(request, new RuntimeOptions());

            if ("OK".equals(response.getBody().getCode()) && response.getBody().getModel() != null) {
                String bizId = response.getBody().getModel().getBizId();
                System.out.println("发送成功，BizId: " + bizId);
                return bizId;
            } else {
                System.out.println("发送失败: " + response.getBody().getMessage());
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 校验验证码
     *
     * @param phoneNumber 手机号
     * @param inputCode   用户输入的验证码
     * @return 校验是否通过
     */
    public boolean checkVerifyCode(String phoneNumber, String inputCode) {
        if (!isValidPhone(phoneNumber)) {
            System.out.println("手机号格式错误: " + phoneNumber);
            return false;
        }

        try {
            CheckSmsVerifyCodeRequest request = new CheckSmsVerifyCodeRequest()
                    .setPhoneNumber(phoneNumber)
                    .setVerifyCode(inputCode);

            CheckSmsVerifyCodeResponse response = client.checkSmsVerifyCodeWithOptions(request, new RuntimeOptions());

            if ("OK".equals(response.getBody().getCode()) && response.getBody().getModel() != null) {
                String result = response.getBody().getModel().getVerifyResult();
                if ("PASS".equals(result)) {
                    System.out.println("✅ 验证通过！");
                    return true;
                } else {
                    System.out.println("❌ 验证失败：验证码不匹配");
                    return false;
                }
            } else {
                System.out.println("接口报错: " + response.getBody().getMessage());
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 简单校验大陆手机号
     */
    private boolean isValidPhone(String phone) {
        return phone != null && phone.matches("^1[3-9]\\d{9}$");
    }

    
}