package com.arka.arka_store.services;

import com.arka.arka_store.mapper.ProductMapper;
import com.arka.arka_store.models.Product;
import com.arka.arka_store.repositories.ProductJpaRepository;
import com.arka.arka_store.resources.request.ProductRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class ProductService {
    private static final Logger log= Logger.getLogger(ProductService.class.getName());

    private final ProductJpaRepository repository;
    private final ProductMapper mapper;

    public Product createProduct(ProductRequest request){
        log.info("Creating product with Name"+request.getName());
        validateBySku(request.getSku());
        Product newProduct=mapper.requestToDomain(request);
        return repository.save(newProduct);
    }
    public Product updateProduct(Long productId,ProductRequest request){
        Product existingProduct=getById(productId)
                .orElseThrow(()-> new IllegalArgumentException("Product Not Found By Id"+productId));
        validateBySku(existingProduct.getSku());
        Product newProduct=mapper.requestToDomain(request);
        Product updateProduct=modifyProduct(existingProduct,newProduct);
        updateProduct.setUpdateAt(LocalDateTime.now());
        return repository.save(updateProduct);
    }
    public Product incrementStock(String sku,Integer quantity){
        Product existingProduct=getBySku(sku).orElseThrow(()->
                new IllegalArgumentException("Product Not Found By Sku"+sku));
        existingProduct.incrementStock(quantity);
        return repository.save(existingProduct);

    }
    public Product decrementStock(String sku,Integer quantity){
        Product existingProduct=getBySku(sku);
        existingProduct.decrementStock(quantity);
        return repository.save(existingProduct);

    }
    public void deleteProduct(Long productId){
        repository.deleteById(productId);
    }
    public Product getBySku(String sku){
        return repository.findBySku(sku).orElseThrow(()->
                new IllegalArgumentException("Product Not Found By Sku"+sku));

    }
    public Optional<Product> getById(Long productId){
        return repository.findById(productId);
    }
    public List<Product> getAllProducts(){
        return repository.findAll();
    }
    private Product modifyProduct(Product existingProduct,Product newProduct){
        existingProduct.setName(newProduct.getName());
        existingProduct.setDescription(newProduct.getDescription());
        existingProduct.setCategory(newProduct.getCategory());
        existingProduct.setPrice(newProduct.getPrice());
        return existingProduct;
    }
    private void validateBySku(String sku){
        if(repository.existsBySku(sku)){
            throw new IllegalArgumentException("Product Already Exists");
        }
    }

}
