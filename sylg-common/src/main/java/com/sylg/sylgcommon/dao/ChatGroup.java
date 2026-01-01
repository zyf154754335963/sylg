package com.sylg.sylgcommon.dao;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 群组基础信息表
 * chat_group
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ChatGroup implements Serializable {
    /**
     * 群ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 群名称
     */
    private String name;

    /**
     * 群主用户ID
     */
    private Long ownerId;

    /**
     * 群头像URL
     */
    private String avatar;

    /**
     * 群公告内容
     */
    private String notice;

    /**
     * 群最大成员数 (默认500)
     */
    private Integer maxCount;

    /**
     * 加群方式：0-自由加入, 1-需验证, 2-禁止加入
     */
    private Byte joinType;

    /**
     * 群状态：0-解散, 1-正常, 2-封禁
     */
    private Byte status;

    private static final long serialVersionUID = 1L;
}