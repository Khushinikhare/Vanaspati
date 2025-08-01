package com.vanaspati.authservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartDto {
    private Long buyerId;
    private Long productId;
    private String productName;
    private String imageUrl;
    private Float price;
    private Integer quantity;
}
