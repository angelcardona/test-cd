package com.arka.arka_store.mapper;

import com.arka.arka_store.models.Customer;
import com.arka.arka_store.resources.request.CustomerRequest;
import com.arka.arka_store.resources.response.CustomerResponse;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer customerRequestToDomain(CustomerRequest customer){
        return new Customer(
                customer.getDNI(),
                customer.getName(),
                customer.getFamilyName(),
                customer.getEmail()
        );
    }
    public CustomerResponse customerToResponse(Customer customer){
        return new CustomerResponse(
                customer.getDNI(),
                customer.getName(),
                customer.getEmail()
        );
    }
}
