package com.vzw.Product_Catalog_Service.service;


import com.vzw.Product_Catalog_Service.web.dto.PageResponse;
import com.vzw.Product_Catalog_Service.web.dto.ProductCreateRequest;
import com.vzw.Product_Catalog_Service.web.dto.ProductResponse;
import com.vzw.Product_Catalog_Service.web.dto.ProductUpdateRequest;
import org.springframework.data.domain.Pageable;

public interface ProductService {

    ProductResponse createProduct(ProductCreateRequest request);

    ProductResponse updateProduct(Long productId, ProductUpdateRequest request);

    ProductResponse getById(Long id);

    PageResponse<ProductResponse> searchProducts(Long categoryId,
                                                 String text,
                                                 Pageable pageable);

    void deleteProduct(Long id);
}


