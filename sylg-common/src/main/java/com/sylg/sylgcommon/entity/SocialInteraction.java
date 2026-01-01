package com.sylg.sylgcommon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "social_interaction", schema = "db_sylg", indexes = {
        @Index(name = "idx_moment_id", columnList = "moment_id"),
        @Index(name = "idx_user_id", columnList = "user_id")
})
public class SocialInteraction {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "moment_id", nullable = false)
    private Long momentId;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @NotNull
    @Column(name = "type", nullable = false)
    private Byte type;

    @Size(max = 512)
    @Column(name = "content", length = 512)
    private String content;

    @Column(name = "reply_to_uid")
    private Long replyToUid;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_time")
    private Instant createTime;

}