package com.vzw.Product_Catalog_Service.web.mapper;



import com.vzw.Product_Catalog_Service.domain.model.Category;
import com.vzw.Product_Catalog_Service.web.dto.CategoryDto;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public CategoryDto toDto(Category category) {
        if (category == null) {
            return null;
        }
        Long parentId = category.getParent() != null ? category.getParent().getId() : null;
        return new CategoryDto(
                category.getId(),
                category.getName(),
                category.getSlug(),
                parentId,
                category.isActive()
        );
    }

    @Override
    public Category toEntity(CategoryDto dto) {
        if (dto == null) {
            return null;
        }
        Category category = new Category();
        category.setName(dto.getName());
        category.setSlug(dto.getSlug());
        category.setActive(dto.isActive());
        // Parent will be set in service after fetching from DB
        return category;
    }

    @Override
    public void updateEntityFromDto(CategoryDto dto, Category category) {
        if (dto == null || category == null) {
            return;
        }
        category.setName(dto.getName());
        category.setSlug(dto.getSlug());
        category.setActive(dto.isActive());
    }
}

