package com.arka.arka_store.controllers;

import com.arka.arka_store.mapper.CategoryMapper;
import com.arka.arka_store.resources.request.CategoryRequest;
import com.arka.arka_store.resources.response.CategoryResponse;
import com.arka.arka_store.resources.response.ProductResponse;
import com.arka.arka_store.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService service;
    private final CategoryMapper mapper;

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody CategoryRequest request){
        CategoryResponse categoryResponse=mapper.categoryToResponse(service.createCategory(request));
        return ResponseEntity.ok(categoryResponse);
    }
    @PostMapping("update/{categoryId}")
    public ResponseEntity<CategoryResponse> updateCategory(
            @PathVariable("categoryId")Long categoryId,
            @RequestBody CategoryRequest request){
        CategoryResponse categoryResponse=mapper.categoryToResponse(service.updateCategory(categoryId,request));
        return ResponseEntity.ok(categoryResponse);
    }
    @DeleteMapping("/delete/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("categoryId")Long categoryId){
        service.deleteCategory(categoryId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable("categoryId")Long categoryId){
        return service.getCategoryById(categoryId).map(mapper::categoryToResponse)
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategories(){
        List<CategoryResponse> categoryResponse=service.getAllCategories()
                .stream().map(mapper::categoryToResponse).toList();
        return ResponseEntity.ok(categoryResponse);
    }
}
