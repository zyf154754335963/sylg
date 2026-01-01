package com.sylg.sylgcommon.dao;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AI主动交互任务表
 * ai_schedule_task
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AiScheduleTask implements Serializable {
    /**
     * 主键ID，采用雪花算法生成
     */
    private Long id;

    /**
     * 关联用户ID
     */
    private Long userId;

    /**
     * 任务计划执行日期
     */
    private Date taskDate;

    /**
     * 任务触发时间点
     */
    private Date triggerTime;

    /**
     * 任务状态：0-待执行, 1-已执行, 2-已取消
     */
    private Byte status;

    /**
     * 意图标识 (如: wake_up, sleep_remind)
     */
    private String intent;

    private static final long serialVersionUID = 1L;
}