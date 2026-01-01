package com.sylg.sylgcommon.context;


public class UserContextHolder {
    // 存储用户ID，Long类型
    private static final ThreadLocal<Long> userIdTL = new ThreadLocal<>();

    public static void setUserId(Long userId) {
        userIdTL.set(userId);
    }

    public static Long getUserId() {
        return userIdTL.get();
    }

    public static void remove() {
        userIdTL.remove();
    }
}