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
@Table(name = "group_member", schema = "db_sylg", indexes = {
        @Index(name = "idx_user_id", columnList = "user_id")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_group_user", columnNames = {"group_id", "user_id"})
})
public class GroupMember {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "group_id", nullable = false)
    private Long groupId;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Size(max = 64)
    @Column(name = "alias_name", length = 64)
    private String aliasName;

    @ColumnDefault("0")
    @Column(name = "role")
    private Byte role;

    @Column(name = "mute_end_time")
    private Instant muteEndTime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "join_time")
    private Instant joinTime;

}