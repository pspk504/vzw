package com.vzw.Product_Catalog_Service.service.impls;




import com.vzw.Product_Catalog_Service.constants.Messages;
import com.vzw.Product_Catalog_Service.domain.model.Category;
import com.vzw.Product_Catalog_Service.domain.repository.CategoryRepository;
import com.vzw.Product_Catalog_Service.exception.NotFoundException;
import com.vzw.Product_Catalog_Service.service.CategoryService;
import com.vzw.Product_Catalog_Service.web.dto.CategoryDto;
import com.vzw.Product_Catalog_Service.web.mapper.CategoryMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository,
                               CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public CategoryDto createCategory(CategoryDto request) {
        Category category = categoryMapper.toEntity(request);

        if (request.getParentId() != null) {
            Category parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new NotFoundException(
                            String.format(Messages.CATEGORY_NOT_FOUND, request.getParentId())));
            category.setParent(parent);
        }

        category = categoryRepository.save(category);
        return categoryMapper.toDto(category);
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryDto request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        String.format(Messages.CATEGORY_NOT_FOUND, id)));

        categoryMapper.updateEntityFromDto(request, category);

        if (request.getParentId() != null) {
            Category parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new NotFoundException(
                            String.format(Messages.CATEGORY_NOT_FOUND, request.getParentId())));
            category.setParent(parent);
        } else {
            category.setParent(null);
        }

        category = categoryRepository.save(category);
        return categoryMapper.toDto(category);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDto getCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        String.format(Messages.CATEGORY_NOT_FOUND, id)));
        return categoryMapper.toDto(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toDto)
                .toList();
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        String.format(Messages.CATEGORY_NOT_FOUND, id)));

        category.setActive(false); // soft delete
        categoryRepository.save(category);
    }
}

