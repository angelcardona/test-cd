package com.arka.arka_store.mapper;

import com.arka.arka_store.models.Product;
import com.arka.arka_store.resources.request.ProductRequest;
import com.arka.arka_store.resources.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product requestToDomain(ProductRequest request){
        return new Product(
                request.getSku(),
                request.getName(),
                request.getDescription(),
                request.getCategory(),
                request.getPrice(),
                request.getStock()
        );
    }
    public ProductResponse productToResponse(Product product){
        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getName(),
                product.getDescription(),
                product.getCategory(),
                product.getCreateAt(),
                product.getPrice(),
                product.getStock(),
                product.getUpdateAt()
        );
    }
}
