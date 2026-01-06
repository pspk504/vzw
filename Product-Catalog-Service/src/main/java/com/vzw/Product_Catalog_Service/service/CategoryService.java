package com.vzw.Product_Catalog_Service.service;




import com.vzw.Product_Catalog_Service.web.dto.CategoryDto;

import java.util.List;

public interface CategoryService {

    CategoryDto createCategory(CategoryDto request);

    CategoryDto updateCategory(Long id, CategoryDto request);

    CategoryDto getCategory(Long id);

    List<CategoryDto> getAllCategories();

    void deleteCategory(Long id); // could be soft-delete
}

