package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AI记忆文本冷备表
 * ai_memory_backup
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AiMemoryBackup implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 关联用户ID
     */
    private Long userId;

    /**
     * 记忆摘要文本内容
     */
    private String content;

    /**
     * 记忆重要级：1-普通, 2-重要, 3-核心
     */
    private Byte level;

    /**
     * 备份入库时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}