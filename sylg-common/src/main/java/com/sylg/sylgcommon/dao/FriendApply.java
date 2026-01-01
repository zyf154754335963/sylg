package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 好友申请记录表
 * friend_apply
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class FriendApply implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 申请发起人ID
     */
    private Long applicantId;

    /**
     * 被申请人ID
     */
    private Long targetId;

    /**
     * 申请验证消息
     */
    private String applyMsg;

    /**
     * 处理状态：0-待处理, 1-已同意, 2-已拒绝
     */
    private Byte status;

    /**
     * 处理回复/拒绝理由
     */
    private String auditMsg;

    /**
     * 申请发起时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}