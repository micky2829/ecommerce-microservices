package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.dto.CartRequest;
import com.example.entity.Cart;
import com.example.service.CartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService service;

    @PostMapping("/add")
    public Cart addToCart(@RequestBody CartRequest request) {
        return service.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<Cart> getCart(@PathVariable Long userId) {
        return service.getCart(userId);
    }

    @DeleteMapping("/remove/{id}")
    public String removeItem(@PathVariable Long id) {

        service.removeItem(id);

        return "Item Removed";
    }

    @DeleteMapping("/clear/{userId}")
    public String clearCart(@PathVariable Long userId) {

        service.clearCart(userId);

        return "Cart Cleared";
    }
}