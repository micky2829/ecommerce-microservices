package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.example.entity.Product;
import com.example.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public Product createProduct(
            @RequestHeader("ROLE") String role,
            @RequestBody Product product) {

    	if (!role.equals("ADMIN")) {
    	    throw new ResponseStatusException(
    	            HttpStatus.FORBIDDEN,
    	            "Access Denied");
    	}

        return service.save(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return service.getProduct(id);
    }
    @GetMapping("/test")
    public String test() {
        return "Product Service Working";
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product Deleted Successfully";
    }
}