package com.arka.arka_store.controllers;

import com.arka.arka_store.mapper.CustomerMapper;
import com.arka.arka_store.resources.request.CustomerRequest;
import com.arka.arka_store.resources.response.CustomerResponse;
import com.arka.arka_store.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;
    private final CustomerMapper mapper;

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CustomerRequest customerRequest){
        CustomerResponse newCustomer=mapper.customerToResponse(service.createCustomer(customerRequest));
        return ResponseEntity.ok(newCustomer);
    }
    @PutMapping("/update/{customerId}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable("customerId")Long customerId,
            @RequestBody CustomerRequest customerRequest){
        CustomerResponse newCustomer=mapper.customerToResponse(service.updateCustomer(customerId,customerRequest));
        return ResponseEntity.ok(newCustomer);
    }
    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable("customerId")Long customerId){
        service.deleteCustomer(customerId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getById(@PathVariable("customerId")Long customerId){
        CustomerResponse customer=mapper.customerToResponse(service.getCustomerById(customerId));
        return ResponseEntity.ok(customer);
    }
    @GetMapping("/DNI/{DNI}")
    public ResponseEntity<CustomerResponse> getCustomerByDNI(@PathVariable("DNI")String DNI){
        return service.getByDNI(DNI).map(mapper::customerToResponse).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers(){
        List<CustomerResponse> customers=service.getAllCustomer().stream()
                .map(mapper::customerToResponse).toList();
        return ResponseEntity.ok(customers);
    }
}
