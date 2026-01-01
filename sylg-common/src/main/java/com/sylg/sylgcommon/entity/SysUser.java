package com.sylg.sylgcommon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "sys_user", schema = "db_sylg", uniqueConstraints = {
        @UniqueConstraint(name = "uk_sylg_id", columnNames = {"sylg_id"}),
        @UniqueConstraint(name = "uk_phone", columnNames = {"phone"}),
        @UniqueConstraint(name = "uk_email", columnNames = {"email"})
})
public class SysUser {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 32)
    @Column(name = "sylg_id", length = 32)
    private String sylgId;

    @Size(max = 64)
    @Column(name = "nickname", length = 64)
    private String nickname;

    @Size(max = 255)
    @Column(name = "avatar")
    private String avatar;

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

    @Size(max = 255)
    @Column(name = "signature")
    private String signature;

    @ColumnDefault("0")
    @Column(name = "gender")
    private Byte gender;

    @Column(name = "birthday")
    private LocalDate birthday;

    @ColumnDefault("1")
    @Column(name = "status")
    private Byte status;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_time")
    private Instant createTime;

}