package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 历史消息OSS索引表
 * im_msg_index
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ImMsgIndex implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 关联的会话ID
     */
    private String conversationId;

    /**
     * 归档日期 (格式 yyyy-MM-dd)
     */
    private Date dateStr;

    /**
     * 分片序号 (默认1，超大群消息过多时分片)
     */
    private Integer partNum;

    /**
     * OSS 文件下载地址 (存储JSON格式消息体)
     */
    private String ossUrl;

    /**
     * 文件大小 (单位: kb)，用于预判流量
     */
    private Long fileSize;

    /**
     * 该文件内包含的消息条数
     */
    private Integer msgCount;

    /**
     * 归档任务执行时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}