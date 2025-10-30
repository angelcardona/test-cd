package com.arka.arka_store.factory;

import com.arka.arka_store.mapper.OrderMapper;
import com.arka.arka_store.models.Order;
import com.arka.arka_store.resources.request.OrderRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderFactory {

    private final OrderMapper mapper;
    public Order createOrder(OrderRequest request){
        var id= UUID.randomUUID();
        Order order= mapper.requestToDomain(request);
        order.setId(id);
        return order;
    }
}
