package com.arka.arka_store.controllers;

import com.arka.arka_store.mapper.ProductMapper;
import com.arka.arka_store.resources.request.ProductRequest;
import com.arka.arka_store.resources.response.ProductResponse;
import com.arka.arka_store.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;
    private final ProductMapper mapper;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest request){
        ProductResponse productResponse=mapper.productToResponse(service.createProduct(request));
        return ResponseEntity.ok(productResponse);
    }
    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable("productId")Long productId,
            @RequestBody ProductRequest request){
        ProductResponse productResponse= mapper.productToResponse(service.updateProduct(productId,request));
        return ResponseEntity.ok(productResponse);
    }
    @PostMapping("/{sku}")
    public ResponseEntity<ProductResponse> incrementStock(
            @PathVariable("sku")String sku,
            @RequestParam("quantity")Integer quantity){
        ProductResponse productResponse=mapper.productToResponse(service.incrementStock(sku,quantity));
        return ResponseEntity.ok(productResponse);
    }
    @PostMapping("/{sku}")
    public ResponseEntity<ProductResponse> decrementStock(
            @PathVariable("sku")String sku,
            @RequestParam("quantity")Integer quantity){
        ProductResponse productResponse=mapper.productToResponse(service.decrementStock(sku,quantity));
        return ResponseEntity.ok(productResponse);
    }
    @GetMapping("/{sku}")
    public ResponseEntity<ProductResponse> getProductBySku(@PathVariable("sku")String sku){
        return service.getBySku(sku).map(mapper::productToResponse)
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable("productId")Long productId){
        return service.getById(productId).map(mapper::productToResponse)
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts(){
        List<ProductResponse> products=service.getAllProducts().stream()
                .map(mapper::productToResponse).toList();
        return ResponseEntity.ok(products);
    }

}
