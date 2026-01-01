package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 朋友圈互动表(点赞/评论)
 * social_interaction
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SocialInteraction implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 关联的动态ID
     */
    private Long momentId;

    /**
     * 互动操作的用户ID
     */
    private Long userId;

    /**
     * 互动类型：1-点赞, 2-评论
     */
    private Byte type;

    /**
     * 评论内容 (若为点赞则此字段为空)
     */
    private String content;

    /**
     * 回复目标用户ID (楼中楼回复时使用)
     */
    private Long replyToUid;

    /**
     * 互动产生时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}