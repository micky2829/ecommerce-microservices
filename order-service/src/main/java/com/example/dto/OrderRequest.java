package com.example.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderRequest {

    private Long userId;
    private Long productId;
    private Integer quantity;
    private BigDecimal totalAmount;
}
