package com.sylg.sylgcommon.utils;


import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;

public class SnowflakeIdUtil {

    // TODO 这里需要修改 workerId 和 datacenterId 的读取逻辑
    // workerId 和 datacenterId 应从配置文件读且创建配置类使得没有配置的情况下自动根据自身的IP算出一个
    private static final Snowflake snowflake = IdUtil.getSnowflake(1, 1);

    /**
     * 生成下一个 ID (Long)
     */
    public static Long nextId() {
        return snowflake.nextId();
    }

    /**
     * 生成下一个 ID (String)
     */
    public static String nextIdStr() {
        return snowflake.nextIdStr();
    }
}
