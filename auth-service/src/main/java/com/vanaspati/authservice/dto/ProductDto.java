package com.vanaspati.authservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDto {
    private String name;
    private String category;
    private String description;
    private Float price;
    private String imageUrl;
    private String deliveryTime;
    private String status;
    private Float sale;
    private Long sellerId;
}
