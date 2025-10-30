package com.arka.arka_store.models;

import com.arka.arka_store.Exeptions.InsufficientStock;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity(name = "products")
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String sku;
    private String name;
    private String description;
    @ManyToOne
    private Category category;
    private LocalDateTime createAt;
    private Double price;
    private Integer totalStock;
    private Integer reservedStock=0;
    private LocalDateTime updateAt;

    public Product( String sku,String name, String description, Category category, Double price, Integer totalStock) {
        this.sku=sku;
        this.name = name;
        this.description = description;
        this.category = category;
        this.createAt = LocalDateTime.now();
        this.price = price;
        this.totalStock = totalStock;

    }
    public void incrementStock(Integer quantity){
        if(quantity<0){
            throw new IllegalArgumentException("Quantity must be Valid");
        }
        this.totalStock += quantity;
    }
    public void decrementStock(Integer quantity){
        if(quantity<0 | quantity>this.totalStock){
            throw new IllegalArgumentException("Quantity must be Valid");
        }
        this.totalStock -= quantity;
    }
    public void reserveStock(Integer quantity){
        if(quantity<0 | quantity>this.totalStock){
            throw new IllegalArgumentException("Quantity must be Valid");
        }
        this.reservedStock+=quantity;
    }
    public Integer getAvailableStock(){
        return this.totalStock-reservedStock;
    }
    public void recoveryStock(Integer quantity){
        this.reservedStock-=quantity;
    }
    public void validateStock(Integer quantity){
        if(quantity<0){
            throw new IllegalArgumentException("Quantity must be Valid");
        }
        if (totalStock<quantity){
            throw new InsufficientStock("The Sock isn't enough for process Order");
        }
    }
}
