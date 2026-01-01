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
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "im_msg_index", schema = "db_sylg", indexes = {
        @Index(name = "idx_conversation_date", columnList = "conversation_id, date_str")
})
public class ImMsgIndex {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 64)
    @NotNull
    @Column(name = "conversation_id", nullable = false, length = 64)
    private String conversationId;

    @NotNull
    @Column(name = "date_str", nullable = false)
    private LocalDate dateStr;

    @ColumnDefault("1")
    @Column(name = "part_num")
    private Integer partNum;

    @Size(max = 255)
    @NotNull
    @Column(name = "oss_url", nullable = false)
    private String ossUrl;

    @ColumnDefault("0")
    @Column(name = "file_size")
    private Long fileSize;

    @ColumnDefault("0")
    @Column(name = "msg_count")
    private Integer msgCount;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_time")
    private Instant createTime;

}