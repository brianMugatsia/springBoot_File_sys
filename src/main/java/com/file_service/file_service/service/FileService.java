package com.file_service.file_service.service;

import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface FileService {

    String uploadFile(MultipartFile file);

    List<String> getAllFiles();

    byte[] downloadFile(String fileName);
}
