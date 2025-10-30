package com.arka.arka_store.services;

import com.arka.arka_store.mapper.CustomerMapper;
import com.arka.arka_store.models.Customer;
import com.arka.arka_store.repositories.CustomerJpaRepository;
import com.arka.arka_store.resources.request.CustomerRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final static Logger log=Logger.getLogger(CustomerService.class.getName());
    private final CustomerJpaRepository repository;
    private final CustomerMapper mapper;

    public Customer createCustomer(CustomerRequest customerRequest){
        log.info("Creating Customer By Name:"+customerRequest.getName());
        validateExistsCustomer(customerRequest.getDNI());
        Customer newCustomer=mapper.customerRequestToDomain(customerRequest);
        log.info("The Customer is being saving in the database");
        return repository.save(newCustomer);
    }
    public Customer updateCustomer(Long customerId,CustomerRequest customerRequest){
        Customer existingCustomer=getCustomerById(customerId);
        existingCustomer.setName(customerRequest.getName());
        existingCustomer.setFamilyName(customerRequest.getFamilyName());
        existingCustomer.setEmail(customerRequest.getEmail());
        return repository.save(existingCustomer);
    }
    public void deleteCustomer(Long customerId){
        repository.deleteById(customerId);
    }
    public Optional<Customer> getByDNI(String DNI){
        return repository.findByDNI(DNI);

    }
    public List<Customer> getAllCustomer(){
        return repository.findAll();
    }
    public Customer getCustomerById(Long customerId){
        return repository.findById(customerId)
                .orElseThrow(()->new IllegalArgumentException("Customer Not Found By Id : "+customerId));
    }

    private void validateExistsCustomer(String DNI){
        if (repository.existsByDNI(DNI)){
            throw new IllegalArgumentException("Customer Already Exists");
        }
    }

}
