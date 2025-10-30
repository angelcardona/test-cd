package com.arka.arka_store.services;

import com.arka.arka_store.models.Item;
import com.arka.arka_store.models.Product;
import com.arka.arka_store.repositories.ItemJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ItemService {
    @Autowired
    private ItemJpaRepository repository;
    @Autowired
    private ProductService productService;


    public Item createItem(Item item){
        Product product=productService.getBySku(item.getProductSku());
        item.setPrice(product.getPrice());
        return repository.save(item);
    }
    public Item getById(Long itemId){
        return repository.findById(itemId).
                orElseThrow(()->new IllegalArgumentException("Item not found By Id"));
    }
    public Item updateItem(Long itemId,Item newItem){
        Item existingItem=getById(itemId);
        existingItem.setQuantity(newItem.getQuantity());
        return repository.save(existingItem);
    }
    public void deleteItem(Long itemId){
        repository.deleteById(itemId);
    }
}
