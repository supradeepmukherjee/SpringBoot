package com.supradeep.jpa.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter @Setter
public class OrderDto {
    private Long id;
    private Long productId;
    private String productName;
    private BigDecimal priceAtPurchase;
    private UserDto user;
}
