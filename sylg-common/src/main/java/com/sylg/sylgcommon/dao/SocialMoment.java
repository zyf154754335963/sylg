package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 朋友圈动态表
 * social_moment
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SocialMoment implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 发布者用户ID
     */
    private Long userId;

    /**
     * 动态文本内容
     */
    private String content;

    /**
     * 媒体文件列表 (JSON数组格式)
     */
    private String mediaFiles;

    /**
     * 可见性：1-公开, 2-仅好友, 3-私密
     */
    private Byte visibility;

    /**
     * 发布时的地理位置信息
     */
    private String location;

    /**
     * 发布时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}