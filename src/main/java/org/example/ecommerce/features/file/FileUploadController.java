package org.example.ecommerce.features.file;

import lombok.RequiredArgsConstructor;
import org.example.ecommerce.features.file.dto.FileUploadResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileUploadController {

    private final FileUploadService fileUploadService;

    @ResponseStatus(HttpStatus.CREATED)
//    @PostMapping
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE) // to test with swagger
    public FileUploadResponse upload(@RequestPart MultipartFile file) {
        return fileUploadService.upload(file);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/multiple")
    public List<FileUploadResponse> uploadMultiple(@RequestPart List<MultipartFile> files){
        return fileUploadService.uploadMultiple(files);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("{name}")
    public void deleteByName(@PathVariable String name){
        fileUploadService.deleteByName(name);
    }

}
