package com.arka.arka_store.services;

import com.arka.arka_store.factory.OrderFactory;
import com.arka.arka_store.models.*;
import com.arka.arka_store.repositories.OrderJpaRepository;
import com.arka.arka_store.resources.request.OrderRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final static Logger log=Logger.getLogger(OrderService.class.getName());
    private final OrderFactory factory;
    private final OrderJpaRepository repository;
    private final ProductService productService;
    private final ItemService itemService;
    private final PaymentService paymentService;

    @Transactional
    public Order createOrder(OrderRequest request){
        Order newOrder=factory.createOrder(request);
        newOrder.switchToProcessing();
        validateStock(newOrder.getItems());
        reserveStock(newOrder.getItems());
        createOrderStatusHistory(newOrder.getId(),null,newOrder.getStatus());
        newOrder.calculateTotal();
        return repository.save(newOrder);
    }
    public Order processOrder(UUID orderId){
        Order existingOrder=getOrderById(orderId);
        existingOrder.validateCanProcess();
        existingOrder.switchToWaitingPayment();
        createOrderStatusHistory(orderId,OrderStatus.PENDING,existingOrder.getStatus());
        StringBuilder paymentInfo=processPayment(existingOrder.getTotal(),orderId);
        return  existingOrder;
    }
    public Order acceptOrder(UUID orderId){
        Order existingOrder=getOrderById(orderId);
        existingOrder.validateCanAccepted();
        decrementStock(existingOrder.getItems());
        createOrderStatusHistory(orderId,OrderStatus.WAITING_APPROVAL,existingOrder.getStatus());
        return repository.save(existingOrder);
    }
    public Order canceled


    private void decrementStock(List<Item> items){
        for (Item item:items){
            Product product=productService.getBySku(item.getProductSku());
            product.decrementStock(item.getQuantity());
        }
    }
    private void reserveStock(List<Item> items){
        for (Item item:items){
            Product product=productService.getBySku(item.getProductSku());
            product.reserveStock(item.getQuantity());
        }
    }
    private void validateStock(List<Item>items){
        for (Item item:items){
            Product product=productService.getBySku(item.getProductSku());
            product.validateStock(item.getQuantity());
        }
    }
    private void recoveryStock(String productSku,Integer quantity){
        Product existingProduct=productService.getBySku(productSku);
        existingProduct.recoveryStock(quantity);

    }
    private Order updateOrder(UUID orderId,Item newItem){
        Order existingOrder=getOrderById(orderId);
        existingOrder.validateCanUpdate();
        for(Item item: existingOrder.getItems()){
            if (item.getProductSku().equals(newItem.getProductSku())){
                Product updatedProduct=productService.getBySku(newItem.getProductSku());
                updatedProduct.recoveryStock(item.getQuantity());
                updatedProduct.validateStock(newItem.getQuantity());
                updatedProduct.reserveStock(item.getQuantity());
                itemService.updateItem(item.getId(),newItem);
            }
        }
        return repository.save(existingOrder);
    }
    public Order removeItem(UUID orderId,Long itemId){
        Order existingOrder=getOrderById(orderId);
        existingOrder.validateCanUpdate();
        existingOrder.removeItem(itemId);
        return repository.save(existingOrder);
    }
    public Order addItem(UUID orderId,Item item){
        Order existingOrder=getOrderById(orderId);
        existingOrder.validateCanUpdate();
        existingOrder.addItem(item);
        return repository.save(existingOrder);
    }


    private Order getOrderById(UUID orderId){
        return repository.findById(orderId)
                .orElseThrow(()->new IllegalArgumentException("Order not Found By Id"+orderId));
    }
    private StringBuilder processPayment(Double totalAmount, UUID orderId){
        Payment payment = new Payment(totalAmount,orderId);
        return paymentService.processingPayment(payment);
    }

    private void createOrderStatusHistory(UUID orderId,OrderStatus lastStatus, OrderStatus newStatus){
         new StatusOrderHistory(lastStatus,newStatus,orderId);
    }
}
