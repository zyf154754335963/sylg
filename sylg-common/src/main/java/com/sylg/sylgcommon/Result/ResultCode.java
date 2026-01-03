package com.sylg.sylgcommon.Result;

import lombok.Getter;

/**
 * 状态码枚举
 */
@Getter
public enum ResultCode {

    // 1. 通用状态
    SUCCESS(200, "操作成功"),
    ERROR(500, "系统繁忙，请稍后重试"),

    // 2. 客户端错误 (400-499)
    PARAM_ERROR(400, "参数校验失败"),
    UNAUTHORIZED(401, "您未登录或Token已过期"),
    FORBIDDEN(403, "您没有权限执行该操作"),

    // 3. 业务特定错误 - 用户
    USER_NOT_EXIST(1001, "用户不存在"),
    USER_PASSWORD_ERROR(1002, "用户名或密码错误"),

    // 4. 业务特定错误 - 短信 (SMS)
    SMS_SEND_FAIL(2001, "短信发送失败，请稍后重试"),
    SMS_CODE_ERROR(2002, "验证码错误"),
    SMS_CODE_EXPIRED(2003, "验证码已失效，请重新获取"),
    SMS_PHONE_FORMAT_ERROR(2004, "手机号格式错误"),

    // 5. 业务特定错误 - 邮件 (Mail)
    MAIL_SEND_FAIL(3001, "邮件发送失败"),

    // 6. 业务特定错误 - 文件存储 (OSS)
    FILE_UPLOAD_FAIL(4001, "文件上传失败"),
    FILE_EMPTY(4002, "上传文件不能为空"),
    FILE_DELETE_FAIL(4003, "文件删除失败"),
    FILE_NOT_FOUND(4004, "文件不存在或路径错误");

    private final Integer code;
    private final String mes;

    ResultCode(Integer code, String mes) {
        this.code = code;
        this.mes = mes;
    }
}