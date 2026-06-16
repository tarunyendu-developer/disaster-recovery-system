package com.stackly.disasterrecoverysystem.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "restore_log")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestoreLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long backupId;

    @Enumerated(EnumType.STRING)
    private BackupStatus status;

    private String errorMessage;
}