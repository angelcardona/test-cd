package com.arka.arka_store.resources.response;

import com.arka.arka_store.models.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private Category category;
    private LocalDateTime createAt;
    private Double price;
    private Integer stock;
    private LocalDateTime updateAt;
}
