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
@Table(name = "sys_user_device", schema = "db_sylg", indexes = {
        @Index(name = "idx_user_id", columnList = "user_id")
})
public class SysUserDevice {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Size(max = 20)
    @Column(name = "client_type", length = 20)
    private String clientType;

    @Size(max = 64)
    @Column(name = "device_id", length = 64)
    private String deviceId;

    @Size(max = 64)
    @Column(name = "device_name", length = 64)
    private String deviceName;

    @Size(max = 64)
    @Column(name = "login_ip", length = 64)
    private String loginIp;

    @Column(name = "login_time")
    private Instant loginTime;

    @ColumnDefault("0")
    @Column(name = "status")
    private Byte status;

}