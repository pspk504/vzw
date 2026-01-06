package com.vzw.Product_Catalog_Service.web.controller;




import com.vzw.Product_Catalog_Service.constants.ApiPaths;
import com.vzw.Product_Catalog_Service.service.ProductService;
import com.vzw.Product_Catalog_Service.web.dto.PageResponse;
import com.vzw.Product_Catalog_Service.web.dto.ProductResponse;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.PRODUCTS_PUBLIC)
public class ProductPublicController {

    private final ProductService productService;

    public ProductPublicController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @GetMapping
    public ResponseEntity<PageResponse<ProductResponse>> searchProducts(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String text,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        PageResponse<ProductResponse> response =
                productService.searchProducts(categoryId, text, pageable);

        return ResponseEntity.ok(response);
    }
}
