package com.example.user_management_system.service;

import com.example.user_management_system.exception.InvalidFileException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;
import java.util.UUID;

@Service
public class FileStorageService {

    private static final Path UPLOAD_DIR = Paths.get("uploads", "products");
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "png", "webp");
    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of("image/jpeg", "image/png", "image/webp");

    public String saveFile(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new InvalidFileException("File không được để trống");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new InvalidFileException("File không được vượt quá 5MB");
        }

        String extension = getExtension(file.getOriginalFilename());

        if (!ALLOWED_EXTENSIONS.contains(extension) || !ALLOWED_CONTENT_TYPES.contains(file.getContentType())) {
            throw new InvalidFileException("Chỉ chấp nhận file jpg, png hoặc webp");
        }

        Files.createDirectories(UPLOAD_DIR);

        String fileName = UUID.randomUUID() + "." + extension;

        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, UPLOAD_DIR.resolve(fileName));
        }

        return "/uploads/products/" + fileName;
    }

    private String getExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
    }
}
