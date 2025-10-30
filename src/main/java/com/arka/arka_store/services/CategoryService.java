package com.arka.arka_store.services;

import com.arka.arka_store.mapper.CategoryMapper;
import com.arka.arka_store.models.Category;
import com.arka.arka_store.repositories.CategoryJpaRepository;
import com.arka.arka_store.resources.request.CategoryRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryJpaRepository repository;
    private final CategoryMapper mapper;

    public Category createCategory(CategoryRequest request){
        Category newCategory=mapper.categoryRequestToDomain(request);
        return repository.save(newCategory);
    }
    public Category updateCategory(Long categoryId,CategoryRequest request){
        Category existing=getCategoryById(categoryId)
                .orElseThrow(()->new IllegalArgumentException("Category not Found By Id"+categoryId));
        return modifyCategory(existing,request);
    }
    public void deleteCategory(Long categoryId){
        repository.deleteById(categoryId);
    }
    public List<Category> getAllCategories(){
        return repository.findAll();
    }
    public Optional<Category> getCategoryById(Long categoryId){
        return repository.findById(categoryId);
    }

    private Category modifyCategory(Category existingCategory,CategoryRequest request){
        existingCategory.setName(request.getName());
        existingCategory.setDescription(request.getDescription());
        existingCategory.setUpdateAt(LocalDateTime.now());
        return existingCategory;
    }
}
