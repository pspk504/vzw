package com.vzw.Product_Catalog_Service.web.mapper;




import com.vzw.Product_Catalog_Service.domain.model.Category;
import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.domain.model.ProductImage;
import com.vzw.Product_Catalog_Service.domain.model.ProductVariant;
import com.vzw.Product_Catalog_Service.web.dto.*;

import java.util.List;

public interface ProductMapper {

    Product toEntity(ProductCreateRequest request, Category category);

    void updateEntity(ProductUpdateRequest request, Product product, Category category);

    ProductResponse toResponse(Product product,
                               List<ProductVariant> variants,
                               List<ProductImage> images,
                               Category category);

    ProductVariant toVariantEntity(ProductVariantDto dto, Product product);

    ProductImage toImageEntity(ProductImageDto dto, Product product);
}

