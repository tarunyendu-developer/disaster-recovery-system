package com.stackly.disasterrecoverysystem.dto;

import com.stackly.disasterrecoverysystem.entity.BackupType;
import lombok.Data;

@Data
public class BackupRequest {

    private BackupType type;
}