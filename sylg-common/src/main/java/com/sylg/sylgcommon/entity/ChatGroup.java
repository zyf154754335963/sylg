package com.sylg.sylgcommon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "chat_group", schema = "db_sylg", indexes = {
        @Index(name = "idx_owner_id", columnList = "owner_id")
})
public class ChatGroup {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 64)
    @Column(name = "name", length = 64)
    private String name;

    @NotNull
    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @Size(max = 255)
    @Column(name = "avatar")
    private String avatar;

    @Lob
    @Column(name = "notice")
    private String notice;

    @ColumnDefault("500")
    @Column(name = "max_count")
    private Integer maxCount;

    @ColumnDefault("0")
    @Column(name = "join_type")
    private Byte joinType;

    @ColumnDefault("1")
    @Column(name = "status")
    private Byte status;

}