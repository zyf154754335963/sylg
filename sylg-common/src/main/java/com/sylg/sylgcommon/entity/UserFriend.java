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
@Table(name = "user_friend", schema = "db_sylg", indexes = {
        @Index(name = "idx_friend_id", columnList = "friend_id")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_friend", columnNames = {"user_id", "friend_id"})
})
public class UserFriend {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @NotNull
    @Column(name = "friend_id", nullable = false)
    private Long friendId;

    @Size(max = 64)
    @Column(name = "remark", length = 64)
    private String remark;

    @Column(name = "group_id")
    private Long groupId;

    @ColumnDefault("1")
    @Column(name = "status")
    private Byte status;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_time")
    private Instant createTime;

}