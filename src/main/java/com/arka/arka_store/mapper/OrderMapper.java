package com.arka.arka_store.mapper;

import com.arka.arka_store.models.Order;
import com.arka.arka_store.resources.request.OrderRequest;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public Order requestToDomain(OrderRequest request){
        return new Order(null,request.items());
    }
}
