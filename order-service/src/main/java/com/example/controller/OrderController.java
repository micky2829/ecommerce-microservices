package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.dto.OrderRequest;
import com.example.entity.Order;
import com.example.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping("/place")
    public Order placeOrder(@RequestBody OrderRequest request) {
        return service.placeOrder(request);
    }

    @GetMapping("/{userId}")
    public List<Order> getOrders(@PathVariable Long userId) {
        return service.getOrders(userId);
    }

    @GetMapping("/details/{id}")
    public Order getOrder(@PathVariable Long id) {
        return service.getOrder(id);
    }

    @PutMapping("/cancel/{id}")
    public String cancelOrder(@PathVariable Long id) {
        return service.cancelOrder(id);
    }
}
