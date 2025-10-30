package com.arka.arka_store.models;

import com.arka.arka_store.Exeptions.InsufficientBonds;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class Payment {
    private UUID id=UUID.randomUUID();
    private String customerDNI;
    private UUID orderId;
    private Double totalAmount;

    public Payment(Double totalAmount, UUID orderId) {
        this.totalAmount = totalAmount;
        this.orderId = orderId;
    }
    public void validPayment(Double bills){
        if (bills <totalAmount){
            throw new InsufficientBonds("The Payment can not be process, the bills isn't enough");
        }
    }
}
