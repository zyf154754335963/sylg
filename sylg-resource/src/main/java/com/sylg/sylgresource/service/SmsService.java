package com.sylg.sylgresource.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 短信服务接口
 * 用于发送短信验证码及校验
 */
@Tag(name = "SMS 短信服务", description = "提供短信验证码发送与校验功能")
public interface SmsService {

    /**
     * 发送短信验证码
     *
     * @param phoneNumber 接收验证码的手机号（需校验格式）
     * @return 阿里云返回的业务ID (BizId)，发送失败返回 null
     */
    @Operation(summary = "发送验证码", description = "向指定手机号发送 6 位数字验证码，有效期 5 分钟")
    String sendVerifyCode(
            @Parameter(description = "手机号码", required = true, example = "13800138000") String phoneNumber
    );

    /**
     * 校验短信验证码
     *
     * @param phoneNumber 手机号
     * @param code 用户输入的验证码
     * @return true 校验通过，false 校验失败
     */
    @Operation(summary = "校验验证码", description = "验证用户输入的短信验证码是否正确")
    boolean checkVerifyCode(
            @Parameter(description = "手机号码", required = true) String phoneNumber,
            @Parameter(description = "用户输入的验证码", required = true) String code
    );
}