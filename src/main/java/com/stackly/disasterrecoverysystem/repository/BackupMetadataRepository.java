package com.stackly.disasterrecoverysystem.repository;

import com.stackly.disasterrecoverysystem.entity.BackupMetadata;
import com.stackly.disasterrecoverysystem.entity.BackupStatus;
import com.stackly.disasterrecoverysystem.entity.BackupType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BackupMetadataRepository extends JpaRepository<BackupMetadata, Long> {

    List<BackupMetadata> findTop1ByTypeAndStatusOrderByTimestampDesc(BackupType type, BackupStatus status);
}