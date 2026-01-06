package com.vzw.Product_Catalog_Service.service;

import com.vzw.Product_Catalog_Service.web.dto.ProductImageDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductImageService {

    ProductImageDto uploadImage(Long productId, MultipartFile file, boolean primary, int sortOrder);

    ProductImageDto updateImageMeta(Long productId, Long imageId, ProductImageDto dto);

    void deleteImage(Long productId, Long imageId);

    void setPrimaryImage(Long productId, Long imageId);

    ProductImageDto getImage(Long imageId);

    List<ProductImageDto> getImagesForProduct(Long productId);
}
