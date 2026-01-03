package com.sylg.sylgresource.controller;

import com.sylg.sylgcommon.Result.Result;
import com.sylg.sylgcommon.Result.ResultCode;
import com.sylg.sylgresource.service.SmsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "01. 短信服务", description = "提供4位短信验证码发送与校验")
@RestController
@RequestMapping("/sms")
@RequiredArgsConstructor
public class SmsController {

    private final SmsService smsService;

    @Operation(summary = "发送验证码", description = "向指定手机号发送 4 位数字验证码，有效期 5 分钟")
    @PostMapping("/send")
    public Result<String> sendVerifyCode(
            @Parameter(description = "手机号码", required = true, example = "13800138000")
            @RequestParam String phoneNumber) {

        if (phoneNumber == null || phoneNumber.length() != 11) {
            return Result.error(ResultCode.SMS_PHONE_FORMAT_ERROR);
        }

        String bizId = smsService.sendVerifyCode(phoneNumber);
        if (bizId != null) {
            // 返回阿里云的业务ID用于追踪
            return Result.success(bizId);
        } else {
            return Result.error(ResultCode.SMS_SEND_FAIL);
        }
    }

    @Operation(summary = "校验验证码", description = "校验用户输入的 4 位验证码是否正确")
    @PostMapping("/check")
    public Result<Boolean> checkVerifyCode(
            @Parameter(description = "手机号码", required = true) @RequestParam String phoneNumber,
            @Parameter(description = "4位验证码", required = true) @RequestParam String code) {

        boolean isPass = smsService.checkVerifyCode(phoneNumber, code);
        if (isPass) {
            return Result.success(true);
        } else {
            return Result.error(ResultCode.SMS_CODE_ERROR);
        }
    }
}