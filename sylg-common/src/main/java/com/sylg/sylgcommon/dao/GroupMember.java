package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 群成员关系表
 * group_member
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class GroupMember implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 群组ID
     */
    private Long groupId;

    /**
     * 成员用户ID
     */
    private Long userId;

    /**
     * 群内昵称
     */
    private String aliasName;

    /**
     * 角色：0-普通成员, 1-管理员, 2-群主
     */
    private Byte role;

    /**
     * 禁言截止时间 (NULL表示未禁言)
     */
    private Date muteEndTime;

    /**
     * 入群时间
     */
    private Date joinTime;

    private static final long serialVersionUID = 1L;
}