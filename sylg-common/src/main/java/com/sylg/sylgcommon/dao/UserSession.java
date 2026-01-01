package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户会话列表
 * user_session
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserSession implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 会话所属用户ID
     */
    private Long userId;

    /**
     * 关联会话ID
     */
    private String conversationId;

    /**
     * 对方ID (单聊为对方UID，群聊为GroupID)
     */
    private Long peerId;

    /**
     * 类型：1-单聊, 2-群聊
     */
    private Byte sessionType;

    /**
     * 未读消息数
     */
    private Integer unreadCount;

    /**
     * 是否置顶：0-False, 1-True
     */
    private Boolean isTop;

    /**
     * 是否免打扰：0-False, 1-True
     */
    private Boolean isDisturb;

    /**
     * 最后一条消息时间 (排序依据)
     */
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}