package com.vanaspati.authservice.entity;

import java.time.LocalDateTime;
import java.util.Locale.Category;

import com.vanaspati.authservice.enums.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends Base{
    @ManyToOne
    private Seller seller;

    private String name;

    @Enumerated(EnumType.ORDINAL)
    private Category category;

    private String description;
    private Float price;
    private String imageUrl;
    private LocalDateTime deliveryTime;

    @Enumerated(EnumType.ORDINAL)
    private Status status;

    private Float sale;
}
