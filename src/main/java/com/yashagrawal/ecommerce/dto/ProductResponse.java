package com.yashagrawal.ecommerce.dto;
import lombok.*;
@Data
@AllArgsConstructor
@Builder

public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private double price;
    private int quantity;
}
