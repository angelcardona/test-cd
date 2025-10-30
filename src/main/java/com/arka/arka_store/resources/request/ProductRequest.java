package com.arka.arka_store.resources.request;

import com.arka.arka_store.models.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    private String sku;
    private String name;
    private String description;
    private Category category;
    private Double price;
    private Integer stock;
}
