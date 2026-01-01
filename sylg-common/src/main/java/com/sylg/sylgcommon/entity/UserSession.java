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
@Table(name = "user_session", schema = "db_sylg", indexes = {
        @Index(name = "idx_user_update", columnList = "user_id, update_time")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_conversation", columnNames = {"user_id", "conversation_id"})
})
public class UserSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Size(max = 64)
    @NotNull
    @Column(name = "conversation_id", nullable = false, length = 64)
    private String conversationId;

    @NotNull
    @Column(name = "peer_id", nullable = false)
    private Long peerId;

    @NotNull
    @Column(name = "session_type", nullable = false)
    private Byte sessionType;

    @ColumnDefault("0")
    @Column(name = "unread_count")
    private Integer unreadCount;

    @ColumnDefault("0")
    @Column(name = "is_top")
    private Boolean isTop;

    @ColumnDefault("0")
    @Column(name = "is_disturb")
    private Boolean isDisturb;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "update_time")
    private Instant updateTime;

}