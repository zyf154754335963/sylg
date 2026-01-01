package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 管理员信息表
 * sys_admin
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysAdmin implements Serializable {
    /**
     * 主键ID，采用雪花算法生成，非自增
     */
    private Long id;

    /**
     * 对外展示ID (类似微信号)
     */
    private String sylgId;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 登录密码 (加盐哈希值)
     */
    private String password;

    /**
     * 密码加密盐值
     */
    private String salt;

    /**
     * 账号状态：0-禁用, 1-正常, 2-锁定
     */
    private Byte status;

    /**
     * 注册入库时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}