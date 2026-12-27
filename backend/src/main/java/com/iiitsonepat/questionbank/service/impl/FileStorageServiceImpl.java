package com.iiitsonepat.questionbank.service.impl;

import com.iiitsonepat.questionbank.dto.resopnse.FileUploadResponse;
import com.iiitsonepat.questionbank.exception.FileStorageException;
import com.iiitsonepat.questionbank.service.FileStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

/** Stores PDFs in a public Supabase Storage bucket. */
@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final RestClient client;
    private final String baseUrl;
    private final String bucket;

    public FileStorageServiceImpl(@Value("${supabase.url}") String url,
                                  @Value("${supabase.key}") String key,
                                  @Value("${supabase.bucket}") String bucket) {
        this.baseUrl = url.replaceAll("/+$", "") + "/storage/v1/object/";
        this.bucket = bucket;
        this.client = RestClient.builder()
                .defaultHeader("apikey", key)
                .defaultHeader("Authorization", "Bearer " + key)
                .build();
    }

    @Override
    public FileUploadResponse storeFile(MultipartFile file, Integer academicYear, Integer semester) {
        if (file.isEmpty()) {
            throw new FileStorageException("File is empty.");
        }
        String original = StringUtils.cleanPath(String.valueOf(file.getOriginalFilename()));
        if (!original.toLowerCase().endsWith(".pdf")) {
            throw new FileStorageException("Only PDF files are allowed.");
        }
        String name = UUID.randomUUID() + ".pdf";
        String path = academicYear + "/semester-" + semester + "/" + name;
        try {
            client.post()
                    .uri(baseUrl + bucket + "/" + path)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(file.getBytes())
                    .retrieve()
                    .toBodilessEntity();
        } catch (IOException | RestClientException ex) {
            throw new FileStorageException("Could not store file.");
        }
        return FileUploadResponse.builder()
                .fileName(name)
                .originalFileName(original)
                .filePath(baseUrl + "public/" + bucket + "/" + path)
                .fileSize(file.getSize())
                .build();
    }

    @Override
    public void deleteFile(String fileUrl) {
        try {
            client.delete()
                    .uri(fileUrl.replace("/object/public/", "/object/"))
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException ex) {
            throw new FileStorageException("Unable to delete file.");
        }
    }
}
