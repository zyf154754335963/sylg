package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 多端登录设备表
 * sys_user_device
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysUserDevice implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 关联用户ID
     */
    private Long userId;

    /**
     * 客户端类型：Web, Android, iOS, PC
     */
    private String clientType;

    /**
     * 设备唯一标识 (UUID/IMEI)
     */
    private String deviceId;

    /**
     * 设备名称 (如: iPhone 15 Pro)
     */
    private String deviceName;

    /**
     * 登录IP地址
     */
    private String loginIp;

    /**
     * 最近登录时间
     */
    private Date loginTime;

    /**
     * 在线状态：0-下线, 1-在线
     */
    private Byte status;

    private static final long serialVersionUID = 1L;
}