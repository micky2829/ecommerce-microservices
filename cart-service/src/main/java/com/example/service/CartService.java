package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.CartRequest;
import com.example.entity.Cart;
import com.example.repoistory.CartRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository repository;

    public Cart addToCart(CartRequest request) {

        Cart cart = Cart.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();

        return repository.save(cart);
    }

    public List<Cart> getCart(Long userId) {
        return repository.findByUserId(userId);
    }

    public void removeItem(Long id) {
        repository.deleteById(id);
    }

    public void clearCart(Long userId) {

        List<Cart> items = repository.findByUserId(userId);

        repository.deleteAll(items);
    }
}