package com.sylg.sylgcommon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ai_config", schema = "db_sylg")
public class AiConfig {
    @Id
    @Column(name = "user_id", nullable = false)
    private Long id;

    @Size(max = 32)
    @ColumnDefault("'AI助手'")
    @Column(name = "ai_nickname", length = 32)
    private String aiNickname;

    @Size(max = 255)
    @Column(name = "ai_avatar")
    private String aiAvatar;

    @Size(max = 64)
    @ColumnDefault("'standard'")
    @Column(name = "tone_model", length = 64)
    private String toneModel;

    @Lob
    @Column(name = "persona_prompt")
    private String personaPrompt;

    @ColumnDefault("1")
    @Column(name = "is_active")
    private Boolean isActive;

}