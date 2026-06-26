package org.example.ecommerce.features.file;

import org.example.ecommerce.features.file.dto.FileUploadResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileUploadService {
    FileUploadResponse upload(MultipartFile file);

    List<FileUploadResponse> uploadMultipart(List<MultipartFile> files);

    void deleteByName(String name);

    Page<FileUploadResponse> findAll(int pageSize, int pageNumber);

    FileUploadResponse findByName(String name);


}
