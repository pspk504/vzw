package com.vzw.Product_Catalog_Service.web.controller;

import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.domain.model.ProductImage;
import com.vzw.Product_Catalog_Service.domain.repository.ProductImageRepository;
import com.vzw.Product_Catalog_Service.domain.repository.ProductRepository;
import com.vzw.Product_Catalog_Service.exception.NotFoundException;
import com.vzw.Product_Catalog_Service.service.ImageStorageService;
import jakarta.transaction.Transactional;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin/products")
public class ProductImageAdminController {

    private final ProductRepository productRepository;
    private final ProductImageRepository imageRepository;
    private final ImageStorageService imageStorageService;

    public ProductImageAdminController(ProductRepository productRepository,
                                       ProductImageRepository imageRepository,
                                       ImageStorageService imageStorageService) {
        this.productRepository = productRepository;
        this.imageRepository = imageRepository;
        this.imageStorageService = imageStorageService;
    }

    @PostMapping("/{productId}/images")
    @Transactional
    public ResponseEntity<Void> uploadProductImage(
            @PathVariable Long productId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(name = "primary", defaultValue = "false") boolean primary,
            @RequestParam(name = "sortOrder", defaultValue = "0") int sortOrder) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + productId));

        // 1) Store file on disk and get URL
        String url = imageStorageService.storeProductImage(productId, file);

        // 2) Save metadata in DB
        ProductImage image = new ProductImage();
        image.setProduct(product);
        image.setUrl(url);
        image.setPrimaryImage(primary);
        image.setSortOrder(sortOrder);

        imageRepository.save(image);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
