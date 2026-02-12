package com.file_service.file_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "files")
public class FileMetaData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String fileType;
    private long size;
    private String filePath;

    // ===== Constructors =====
    public FileMetaData() {
    }

    public FileMetaData(String fileName, String fileType,
            long size, String filePath) {
        this.fileName = fileName;
        this.fileType = fileType;
        this.size = size;
        this.filePath = filePath;
    }

    // ===== Getters =====
    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public long getSize() {
        return size;
    }

    public String getFilePath() {
        return filePath;
    }

    // ===== Setters =====
    public void setId(Long id) {
        this.id = id;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
