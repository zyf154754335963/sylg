package com.sylg.sylgcommon.entity;

import jakarta.persistence.*;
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
@Table(name = "sys_admin", schema = "db_sylg", uniqueConstraints = {
        @UniqueConstraint(name = "uk_sylg_id", columnNames = {"sylg_id"}),
        @UniqueConstraint(name = "uk_phone", columnNames = {"phone"}),
        @UniqueConstraint(name = "uk_email", columnNames = {"email"})
})
public class SysAdmin {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 32)
    @Column(name = "sylg_id", length = 32)
    private String sylgId;

    @Size(max = 20)
    @Column(name = "phone", length = 20)
    private String phone;

    @Size(max = 128)
    @Column(name = "email", length = 128)
    private String email;

    @Size(max = 128)
    @Column(name = "password", length = 128)
    private String password;

    @Size(max = 32)
    @Column(name = "salt", length = 32)
    private String salt;

    @ColumnDefault("1")
    @Column(name = "status")
    private Byte status;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_time")
    private Instant createTime;

}