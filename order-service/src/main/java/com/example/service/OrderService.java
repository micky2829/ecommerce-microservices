package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.OrderRequest;
import com.example.entity.Order;
import com.example.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public Order placeOrder(OrderRequest request) {

        Order order = Order.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .totalAmount(request.getTotalAmount())
                .status("PLACED")
                .build();

        return repository.save(order);
    }

    public List<Order> getOrders(Long userId) {
        return repository.findByUserId(userId);
    }

    public Order getOrder(Long id) {
        return repository.findById(id).orElse(null);
    }

    public String cancelOrder(Long id) {

        Order order = repository.findById(id).orElse(null);

        if(order != null) {
            order.setStatus("CANCELLED");
            repository.save(order);
        }

        return "Order Cancelled";
    }
}