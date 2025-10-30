package com.arka.arka_store.mapper;

import com.arka.arka_store.models.Category;
import com.arka.arka_store.resources.request.CategoryRequest;
import com.arka.arka_store.resources.response.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category categoryRequestToDomain(CategoryRequest category){
        return new Category(
                category.getName(),
                category.getDescription()
        );
    }
    public CategoryResponse categoryToResponse(Category category){
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getCreateAt(),
                category.getUpdateAt()
        );
    }
}
