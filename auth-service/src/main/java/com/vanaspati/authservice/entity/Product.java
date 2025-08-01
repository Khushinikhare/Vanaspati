package com.vanaspati.authservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sellerId;

    private String name;

    private String category; // plant, seed, pot, plantcare

    private String description;

    private Float price;

    private String imageUrl;

    private String deliveryTime;

    private String status; // approved, pending, etc

    private Float sale;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
