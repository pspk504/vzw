package com.vzw.Product_Catalog_Service.service;

import org.springframework.web.multipart.MultipartFile;

public interface ImageStorageService {

    /**
     * Stores the given image file and returns a URL/path
     * that can be used by frontend to load the image.
     */
    String storeProductImage(Long productId, MultipartFile file);
}

