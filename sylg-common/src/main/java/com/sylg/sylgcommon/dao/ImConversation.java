package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 会话注册表
 * im_conversation
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ImConversation implements Serializable {
    /**
     * 逻辑主键：单聊=minUID_maxUID，群聊=groupID
     */
    private String id;

    /**
     * 会话类型：1-单聊, 2-群聊
     */
    private Byte type;

    /**
     * 会话首次创建时间
     */
    private Date createTime;

    /**
     * 最后活跃时间 (用于清理死会话)
     */
    private Date lastActiveTime;

    private static final long serialVersionUID = 1L;
}