package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.CategoryDto;
import com.bytecorener.wmsapi.Entity.Category;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.CategoryRepository;
import com.bytecorener.wmsapi.Service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public List<CategoryDto> findAll() {
        return categoryRepository.findAll().stream().map(EntityMapper::toCategoryDto).toList();
    }

    public CategoryDto findById(Long id) {
        return EntityMapper.toCategoryDto(getCategory(id));
    }

    public CategoryDto create(CategoryDto dto) {
        Category category = new Category();
        apply(category, dto);
        return EntityMapper.toCategoryDto(categoryRepository.save(category));
    }

    public CategoryDto update(Long id, CategoryDto dto) {
        Category category = getCategory(id);
        apply(category, dto);
        return EntityMapper.toCategoryDto(categoryRepository.save(category));
    }

    public void delete(Long id) {
        categoryRepository.delete(getCategory(id));
    }

    private void apply(Category category, CategoryDto dto) {
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
    }

    private Category getCategory(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }
}
