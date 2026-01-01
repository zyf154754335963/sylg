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
@Table(name = "social_moment", schema = "db_sylg", indexes = {
        @Index(name = "idx_user_id", columnList = "user_id"),
        @Index(name = "idx_create_time", columnList = "create_time")
})
public class SocialMoment {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Lob
    @Column(name = "content")
    private String content;

    @Lob
    @Column(name = "media_files")
    private String mediaFiles;

    @ColumnDefault("1")
    @Column(name = "visibility")
    private Byte visibility;

    @Size(max = 128)
    @Column(name = "location", length = 128)
    private String location;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_time")
    private Instant createTime;

}