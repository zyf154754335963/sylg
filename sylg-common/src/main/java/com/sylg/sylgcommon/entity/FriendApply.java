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
@Table(name = "friend_apply", schema = "db_sylg", indexes = {
        @Index(name = "idx_applicant_id", columnList = "applicant_id"),
        @Index(name = "idx_target_id", columnList = "target_id")
})
public class FriendApply {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "applicant_id", nullable = false)
    private Long applicantId;

    @NotNull
    @Column(name = "target_id", nullable = false)
    private Long targetId;

    @Size(max = 128)
    @Column(name = "apply_msg", length = 128)
    private String applyMsg;

    @ColumnDefault("0")
    @Column(name = "status")
    private Byte status;

    @Size(max = 128)
    @Column(name = "audit_msg", length = 128)
    private String auditMsg;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_time")
    private Instant createTime;

}