package com.iiitsonepat.questionbank.service;

import com.iiitsonepat.questionbank.dto.resopnse.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    FileUploadResponse storeFile(MultipartFile file, Integer academicYear, Integer semester);

    void deleteFile(String fileUrl);
}
