package com.sylg.sylgcommon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;
import java.time.LocalTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ai_schedule_task", schema = "db_sylg", indexes = {
        @Index(name = "idx_user_id", columnList = "user_id"),
        @Index(name = "idx_date_time", columnList = "task_date, trigger_time")
})
public class AiScheduleTask {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @NotNull
    @Column(name = "task_date", nullable = false)
    private LocalDate taskDate;

    @NotNull
    @Column(name = "trigger_time", nullable = false)
    private LocalTime triggerTime;

    @ColumnDefault("0")
    @Column(name = "status")
    private Byte status;

    @Size(max = 32)
    @Column(name = "intent", length = 32)
    private String intent;

}