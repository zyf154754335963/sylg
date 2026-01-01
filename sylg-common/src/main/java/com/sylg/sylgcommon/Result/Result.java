package com.sylg.sylgcommon.Result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统一响应类
 * 包含字段: code, mes, data, total
 * @param <T> 数据类型
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 状态码
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String mes;

    /**
     * 数据内容
     */
    private T data;

    /**
     * 数据总条数
     */
    private Long total;

    // ================== 核心构建方法 ==================

    /**
     * 核心私有构造方法，所有公共静态方法都调用它
     * 即使 data 为 null，total 也会默认为 0L，避免前端空指针
     */
    private static <T> Result<T> build(ResultCode resultCode, T data, Long total) {
        return new Result<>(
                resultCode.getCode(),
                resultCode.getMes(),
                data,
                total != null ? total : 0L
        );
    }

    // ================== 成功相关方法 (默认使用 ResultCode.SUCCESS) ==================

    /**
     * 成功 - 无数据
     */
    public static <T> Result<T> success() {
        return build(ResultCode.SUCCESS, null, 0L);
    }

    /**
     * 成功 - 单个数据 (非分页)
     */
    public static <T> Result<T> success(T data) {
        return build(ResultCode.SUCCESS, data, 0L);
    }

    /**
     * 成功 - 分页数据
     */
    public static <T> Result<T> success(T data, Long total) {
        return build(ResultCode.SUCCESS, data, total);
    }

    // ================== 失败/自定义相关方法 ==================

    /**
     * 失败 - 使用传入的枚举状态
     * 对应您要求的逻辑：code/mes来自枚举，data为null，total为0
     */
    public static <T> Result<T> error(ResultCode resultCode) {
        return build(resultCode, null, 0L);
    }

    /**
     * 失败 - 使用枚举，但覆盖提示信息 (扩展场景)
     */
    public static <T> Result<T> error(ResultCode resultCode, String customMes) {
        // 这里手动构造，因为要覆盖 mes
        return new Result<>(resultCode.getCode(), customMes, null, 0L);
    }

    /**
     * 自定义返回 - 完全自定义 (通常用于特定业务逻辑)
     */
    public static <T> Result<T> of(ResultCode resultCode, T data) {
        return build(resultCode, data, 0L);
    }
}