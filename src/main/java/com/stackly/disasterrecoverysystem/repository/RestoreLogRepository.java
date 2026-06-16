package com.stackly.disasterrecoverysystem.repository;

import com.stackly.disasterrecoverysystem.entity.RestoreLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestoreLogRepository extends JpaRepository<RestoreLog, Long> {
}