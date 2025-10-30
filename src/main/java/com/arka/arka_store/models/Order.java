package com.arka.arka_store.models;

import com.arka.arka_store.Exeptions.InvalidStatusException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@Getter
@Setter
public class Order {

    private UUID id;
    private LocalDateTime createAt=LocalDateTime.now();
    private OrderStatus status=OrderStatus.PENDING;
    private List<Item> items;
    private Double total;
    private String paymentId;

    public Order(UUID id, List<Item> items) {
        this.id = id;
        this.items = items;

    }

    public void calculateTotal(){
        this.total=items.stream().mapToDouble(Item::calculateTotal).sum();
    }
    public void switchToProcessing(){
        this.status=OrderStatus.PROCESSING;
    }
    public void switchToWaitingPayment(){
        this.status=OrderStatus.WAITING_APPROVAL;
    }
    public void switchToAccepted(){
        this.status=OrderStatus.ACCEPTED;
    }
    public void switchToCanceled(){
        this.status=OrderStatus.CANCELED;
    }
    public void validateCanUpdate(){
        if (!this.status.equals(OrderStatus.PENDING)){
            throw new InvalidStatusException("Order only can be updated if the status is PENDING");
        }
    }
    public void addItem(Item item){
        this.items.add(item);
    }
    public void removeItem(Long itemId){
        this.items.removeIf(item -> item.getId().equals(itemId));
    }
    public void validateCanProcess(){
        if (!this.status.equals(OrderStatus.PENDING)){
            throw new InvalidStatusException("Order only can be updated if the status is PENDING");
        }
    }
    public  void validateCanAccepted(){
        if (!this.status.equals(OrderStatus.WAITING_APPROVAL)){
            throw new InvalidStatusException("Order only can be updated if the status is PENDING");
        }
    }
}
