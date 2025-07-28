package com.vanaspati.authservice.entity;

import com.vanaspati.authservice.enums.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

public class Seller extends Base {
    private String email;
    private String passwod;
    private String name;
    private String contact;
    private String nurseryName;
    private String address;
    private String gstin;

    @Enumerated(EnumType.ORDINAL)
    private Status status;

    private Float revenue;
}
