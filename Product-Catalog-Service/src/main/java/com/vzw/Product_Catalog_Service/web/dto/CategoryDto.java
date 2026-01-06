package com.vzw.Product_Catalog_Service.web.dto;

import lombok.Data;

@Data
public class CategoryDto {

    private Long id;
    private String name;
    private String slug;
    private Long parentId;
    private boolean active;

    public CategoryDto() {}

    public CategoryDto(Long id, String name, String slug, Long parentId, boolean active) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.parentId = parentId;
        this.active = active;
    }

    // getters and setters
}

