package com.sylg.sylgresource.service.impl;

import com.sylg.sylgresource.service.SmsService;
import com.sylg.sylgresource.utils.AliyunSmsUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor // 使用构造器注入依赖
public class SmsServiceImpl implements SmsService {

    private final AliyunSmsUtil aliyunSmsUtil;

    @Override
    public String sendVerifyCode(String phoneNumber) {
        log.info("开始发送短信验证码, 手机号: {}", phoneNumber);
        // 调用 Util 实例方法
        String bizId = aliyunSmsUtil.sendVerifyCode(phoneNumber);
        if (bizId != null) {
            log.info("短信发送成功, BizId: {}", bizId);
        } else {
            log.warn("短信发送失败, 手机号: {}", phoneNumber);
        }
        return bizId;
    }

    @Override
    public boolean checkVerifyCode(String phoneNumber, String code) {
        log.debug("开始校验验证码, 手机号: {}", phoneNumber);
        return aliyunSmsUtil.checkVerifyCode(phoneNumber, code);
    }
}