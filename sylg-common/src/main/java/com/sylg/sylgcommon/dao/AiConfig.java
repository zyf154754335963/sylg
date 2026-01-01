package com.sylg.sylgcommon.dao;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AI个性化设置表
 * ai_config
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AiConfig implements Serializable {
    /**
     * 用户ID (主键，与sys_user一对一)
     */
    private Long userId;

    /**
     * AI 助手的自定义昵称
     */
    private String aiNickname;

    /**
     * AI 助手的头像
     */
    private String aiAvatar;

    /**
     * 语气模型标识 (如: cold, warm, funny)
     */
    private String toneModel;

    /**
     * 用户自定义的人设提示词 (System Prompt)
     */
    private String personaPrompt;

    /**
     * 是否开启AI主动发送消息的功能：0-False, 1-True
     */
    private Boolean isActive;

    private static final long serialVersionUID = 1L;
}