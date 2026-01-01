package com.sylg.sylgcommon.exception;


import com.sylg.sylgcommon.Result.ResultCode;
import lombok.Getter;

@Getter

/*
Biz：是英文单词 Business（业务）的缩写
Exception：Java 中的“异常”
* */
public class BizException extends RuntimeException {
    private final Integer code;
    private final String msg;

    // 构造器：直接传枚举
    public BizException(ResultCode resultCode) {
        super(resultCode.getMes());
        this.code = resultCode.getCode();
        this.msg = resultCode.getMes();
    }

    // 构造器：自定义消息
    public BizException(Integer code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }
}