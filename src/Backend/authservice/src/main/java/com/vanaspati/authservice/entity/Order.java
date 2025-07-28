package com.vanaspati.authservice.entity;

import java.time.LocalDateTime;

import com.vanaspati.authservice.enums.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "orders")
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order extends Base {

    @ManyToOne
    private Product product;

    @ManyToOne 
    private Buyer buyer;

    @ManyToOne
    private Seller seller;

    private Float total;

    @Enumerated(EnumType.ORDINAL)
    private Status status;

    private LocalDateTime orderDate;

    

}
