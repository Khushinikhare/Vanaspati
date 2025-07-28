package com.vanaspati.authservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderResponseDTO {
    private Integer id;
    private Integer productId;
    private Integer buyerId;
    private Integer sellerId;
    private Float total;
    private String status;
    private LocalDateTime orderDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
