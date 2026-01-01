package com.sylg.sylgcommon.Result;

/**
 * 状态码枚举
 */
public enum ResultCode {

    // 1. 通用状态
    SUCCESS(200, "操作成功"),
    ERROR(500, "系统繁忙，请稍后重试"),

    // 2. 客户端错误 (400-499)
    PARAM_ERROR(400, "参数校验失败"),
    UNAUTHORIZED(401, "您未登录或Token已过期"),
    FORBIDDEN(403, "您没有权限执行该操作"),

    // 3. 业务特定错误 (建议使用 1xxx 或 2xxx 等自定义段)
    USER_NOT_EXIST(1001, "用户不存在"),
    USER_PASSWORD_ERROR(1002, "用户名或密码错误"),
    ORDER_STATUS_ERROR(2001, "订单状态异常");

    private final Integer code;
    private final String mes; // 与你的 Result 类字段保持一致

    ResultCode(Integer code, String mes) {
        this.code = code;
        this.mes = mes;
    }

    public Integer getCode() {
        return code;
    }

    public String getMes() {
        return mes;
    }
}