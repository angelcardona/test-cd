package com.arka.arka_store.services;

import com.arka.arka_store.models.Customer;
import com.arka.arka_store.models.Payment;
import com.arka.arka_store.repositories.PaymentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private  PaymentJpaRepository repository;
    private CustomerService customerService;

    public StringBuilder processingPayment(Payment payment){
        Customer customer=customerService.getByDNI(payment.getCustomerDNI())
                .orElseThrow(()->new IllegalArgumentException("customer notFound By Id"));
        StringBuilder paymentInfo=new StringBuilder();
        paymentInfo.append(payment.getId());
        paymentInfo.append(customer.getName());
        paymentInfo.append(customer.getFamilyName());
        paymentInfo.append(customer.getEmail());
        paymentInfo.append(payment.getTotalAmount());
        return paymentInfo;

    }
}
