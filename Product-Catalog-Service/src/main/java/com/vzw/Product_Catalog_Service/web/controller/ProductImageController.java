package com.vzw.Product_Catalog_Service.web.controller;

import com.vzw.Product_Catalog_Service.service.ProductImageService;
import com.vzw.Product_Catalog_Service.web.dto.ProductImageDto;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductImageController {

    private final ProductImageService imageService;

    public ProductImageController(ProductImageService imageService) {
        this.imageService = imageService;
    }

    // CREATE (upload) image for product (ADMIN)
    @PostMapping("/admin/products/{productId}/images1")
    public ResponseEntity<ProductImageDto> uploadImage(
            @PathVariable Long productId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(name = "primary", defaultValue = "false") boolean primary,
            @RequestParam(name = "sortOrder", defaultValue = "0") int sortOrder) {

        ProductImageDto dto = imageService.uploadImage(productId, file, primary, sortOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    // READ: get single image meta (PUBLIC)
    @GetMapping("/products/images/{imageId}")
    public ResponseEntity<ProductImageDto> getImage(@PathVariable Long imageId) {
        return ResponseEntity.ok(imageService.getImage(imageId));
    }

    // READ: get all images for product (PUBLIC)
    @GetMapping("/products/{productId}/images")
    public ResponseEntity<List<ProductImageDto>> getImagesForProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(imageService.getImagesForProduct(productId));
    }

    // UPDATE: update image metadata (ADMIN)
    @PutMapping("/admin/products/{productId}/images/{imageId}")
    public ResponseEntity<ProductImageDto> updateImage(
            @PathVariable Long productId,
            @PathVariable Long imageId,
            @Valid @RequestBody ProductImageDto request) {

        ProductImageDto updated = imageService.updateImageMeta(productId, imageId, request);
        return ResponseEntity.ok(updated);
    }

    // SPECIAL: set primary image (ADMIN)
    @PutMapping("/admin/products/{productId}/images/{imageId}/primary")
    public ResponseEntity<Void> setPrimaryImage(
            @PathVariable Long productId,
            @PathVariable Long imageId) {

        imageService.setPrimaryImage(productId, imageId);
        return ResponseEntity.noContent().build();
    }

    // DELETE: delete image for product (ADMIN)
    @DeleteMapping("/admin/products/{productId}/images/{imageId}")
    public ResponseEntity<Void> deleteImage(
            @PathVariable Long productId,
            @PathVariable Long imageId) {

        imageService.deleteImage(productId, imageId);
        return ResponseEntity.noContent().build();
    }
}
