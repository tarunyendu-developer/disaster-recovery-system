package com.stackly.disasterrecoverysystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "backup_metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BackupMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private BackupType type;

    @Enumerated(EnumType.STRING)
    private BackupTarget target;

    private String storageLocation;

    @Enumerated(EnumType.STRING)
    private BackupStatus status;

    @Column(name = "checksum")
    private String checksum;
    private Long sizeBytes;

    private Instant timestamp;

    private Instant createdAt;


}