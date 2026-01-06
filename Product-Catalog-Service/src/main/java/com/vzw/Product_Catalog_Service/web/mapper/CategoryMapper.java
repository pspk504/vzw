package com.vzw.Product_Catalog_Service.web.mapper;


import com.vzw.Product_Catalog_Service.domain.model.Category;
import com.vzw.Product_Catalog_Service.web.dto.CategoryDto;

public interface CategoryMapper {

    CategoryDto toDto(Category category);

    Category toEntity(CategoryDto dto);

    void updateEntityFromDto(CategoryDto dto, Category category);
}
