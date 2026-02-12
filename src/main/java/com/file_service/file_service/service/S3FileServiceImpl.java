package com.file_service.file_service.service;

import com.file_service.file_service.entity.FileMetaData;
import com.file_service.file_service.repository.FileRepository;
import com.file_service.file_service.exception.FileNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class S3FileServiceImpl implements FileService {

    private final S3Client s3Client;
    private final FileRepository repository;

    private final String bucketName = "your-bucket-name";

    public S3FileServiceImpl(S3Client s3Client,
            FileRepository repository) {
        this.s3Client = s3Client;
        this.repository = repository;
    }

    @Override
    public String uploadFile(MultipartFile file) {
        try {
            String key = file.getOriginalFilename();

            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(
                    request,
                    software.amazon.awssdk.core.sync.RequestBody
                            .fromBytes(file.getBytes()));

            FileMetaData meta = new FileMetaData(
                    key,
                    file.getContentType(),
                    file.getSize(),
                    "s3://" + bucketName + "/" + key);

            repository.save(meta);

            return "File uploaded to AWS S3 successfully";

        } catch (IOException e) {
            throw new RuntimeException("S3 upload failed");
        }
    }

    @Override
    public List<String> getAllFiles() {
        return repository.findAll()
                .stream()
                .map(FileMetaData::getFileName)
                .collect(Collectors.toList());
    }

    @Override
    public byte[] downloadFile(String fileName) {

        FileMetaData meta = repository.findByFileName(fileName);

        if (meta == null) {
            throw new FileNotFoundException("File not found");
        }

        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(bucketName)
                .key(fileName)
                .build();

        return s3Client.getObject(request).readAllBytes();
    }
}
