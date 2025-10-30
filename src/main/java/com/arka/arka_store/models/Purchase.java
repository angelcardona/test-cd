package com.arka.arka_store.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "purchases")
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private LocalDateTime registerAt;
    @Embedded
    private List<PurchaseItem> items;

    public Purchase(List<PurchaseItem> items) {
        this.items = items;
        this.registerAt=LocalDateTime.now();
    }
}
