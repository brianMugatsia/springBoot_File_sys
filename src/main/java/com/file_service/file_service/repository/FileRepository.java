package com.file_service.file_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.file_service.file_service.entity.FileMetaData;

public interface FileRepository extends JpaRepository<FileMetaData, Long> {
    FileMetaData findByFileName(String fileName);
}
