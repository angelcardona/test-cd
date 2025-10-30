package com.arka.arka_store.resources.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {
    private String DNI;
    private String name;
    private String familyName;
    private String email;
}
