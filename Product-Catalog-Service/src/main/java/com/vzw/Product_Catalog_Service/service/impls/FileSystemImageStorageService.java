package com.vzw.Product_Catalog_Service.service.impls;

import com.vzw.Product_Catalog_Service.exception.BusinessException;
import com.vzw.Product_Catalog_Service.service.ImageStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class FileSystemImageStorageService implements ImageStorageService {

    // Base folder on disk where images are stored
    // Example in application.yml:
    // product.images.storage-path: ./uploads/products
    @Value("${product.images.storage-path:./uploads/products}")
    private String storagePath;

    // Base URL prefix to access images
    // Example:
    // product.images.base-url: /images/products
    @Value("${product.images.base-url:/images/products}")
    private String baseUrl;

    @Override
    public String storeProductImage(Long productId, MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException("Empty file uploaded");
        }

        // Create directory if not exists
        Path root = Paths.get(storagePath);
        try {
            Files.createDirectories(root);
        } catch (IOException e) {
            throw new BusinessException("Could not create image directory");
        }

        // Generate unique filename
        String originalName = file.getOriginalFilename();
        String extension = "";
        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(originalName.lastIndexOf("."));
        }

        String fileName = "p" + productId + "_" + UUID.randomUUID() + extension;
        Path destination = root.resolve(fileName);

        try {
            Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new BusinessException("Could not store file: " + originalName);
        }

        // Return URL that frontend can use, e.g. /images/products/p10_abc.jpg
        return baseUrl + "/" + fileName;
    }
}
