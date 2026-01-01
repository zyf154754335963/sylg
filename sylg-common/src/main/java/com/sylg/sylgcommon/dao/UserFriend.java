package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 好友关系表
 * user_friend
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserFriend implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 好友用户ID
     */
    private Long friendId;

    /**
     * 好友备注名
     */
    private String remark;

    /**
     * 所属分组ID
     */
    private Long groupId;

    /**
     * 关系状态：0-拉黑, 1-正常, 2-删除
     */
    private Byte status;

    /**
     * 成为好友的时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}