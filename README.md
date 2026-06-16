# Disaster Recovery & Backup System

## Project Overview

The Disaster Recovery & Backup System is designed to ensure data availability, integrity, and recovery in case of system failures. The system supports automated database backups, file storage backups, encryption, compression, integrity validation, and recovery mechanisms.

The project is built using Spring Boot and MySQL and follows enterprise disaster recovery concepts such as backup scheduling, retention policies, incremental backups, and parallel backup processing.

---

## Features

### Database Backup

* Full database backup using MySQL Dump
* Incremental backup support
* Scheduled backup execution
* Backup versioning using timestamps

### File Storage Backup

* Backup files from uploads directory
* Restore files from backup storage
* Partial file restore support

### Security

* AES encryption of backup files
* SHA-256 checksum validation
* Backup integrity verification

### Recovery

* Database restore from backup
* File restore from backup
* Partial file restore
* Restore activity logging

### Performance & Reliability

* Parallel backup processing
* Retry mechanism for failure handling
* Retention policy for old backup cleanup
* Global exception handling

### Documentation

* Swagger/OpenAPI integration
* REST API documentation

---

## Technology Stack

* Java 21
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Swagger OpenAPI
* Lombok

---

## Project Structure

src/main/java/com/stackly/disasterrecoverysystem

* controller

    * BackupController
    * RestoreController

* service

    * DatabaseBackupService
    * RestoreService
    * EncryptionService
    * CompressionService
    * ChecksumService
    * IncrementalBackupService
    * ParallelBackupService
    * FileStorageBackupService
    * FileRestoreService

* entity

    * BackupMetadata
    * RestoreLog
    * BackupStatus
    * BackupType

* repository

    * BackupMetadataRepository
    * RestoreLogRepository

* scheduler

    * BackupScheduler
    * RetentionScheduler

---

## Database Schema

### backup_metadata

| Field           | Description          |
| --------------- | -------------------- |
| id              | Backup ID            |
| type            | FULL / INCREMENTAL   |
| storageLocation | Backup file location |
| checksum        | SHA-256 checksum     |
| status          | Backup status        |
| timestamp       | Backup creation time |
| createdAt       | Record creation time |

### restore_log

| Field        | Description       |
| ------------ | ----------------- |
| id           | Restore ID        |
| backupId     | Backup reference  |
| status       | Restore status    |
| errorMessage | Failure reason    |
| createdAt    | Restore timestamp |

---

## API Endpoints

### Backup APIs

Create Full Backup

GET /backup

Get All Backups

GET /backups

Get Backup By ID

GET /backups/{id}

Create Incremental Backup

POST /backup/incremental

Create Parallel Backup

GET /backup/parallel

Backup Files

GET /backup/files

---

### Restore APIs

Restore Database

POST /restore

Get Restore History

GET /restore

Restore Files

GET /restore/files

Restore Single File

GET /restore/file/{fileName}

---

## Backup Flow

Database

↓

MySQL Dump

↓

Compression (GZIP)

↓

Encryption (AES)

↓

Checksum Generation

↓

Metadata Storage

↓

Backup Repository

---

## Restore Flow

Encrypted Backup

↓

Decrypt

↓

Decompress

↓

Checksum Validation

↓

Database Restore

↓

Restore Log Entry

---

## How To Run

### Clone Project

git clone <repository-url>

### Configure Database

Update application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/disaster_recovery_db

spring.datasource.username=root

spring.datasource.password=YOUR_PASSWORD

### Run Application

mvn spring-boot:run


## Testing

### Database Recovery Test

1. Insert sample records
2. Create backup
3. Delete records
4. Restore backup
5. Verify records are restored

### File Recovery Test

1. Backup files
2. Delete file
3. Restore file
4. Verify file restored successfully

### Checksum Validation Test

1. Corrupt backup file
2. Attempt restore
3. Verify checksum validation failure

---

## Future Enhancements

* Cloud storage integration (AWS S3)
* Differential backups
* Multi-region backup replication
* Email notifications
* Backup dashboard
* Backup analytics

---

## Author

Tarun Y

Disaster Recovery & Backup System

Stackly Internship Project
