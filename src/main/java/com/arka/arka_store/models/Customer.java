package com.arka.arka_store.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@Getter
@Setter
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String DNI;
    private String name;
    private String familyName;
    private String email;

    public Customer(String DNI, String name, String familyName, String email) {
        this.DNI = DNI;
        this.name = name;
        this.familyName = familyName;
        this.email = email;
    }
}
