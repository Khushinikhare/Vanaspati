package com.vanaspati.authservice.dto;

import com.vanaspati.authservice.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerDto {
    private String name;
    private String email;
    private String password;
    private String contact;
    private String address;
    private String nurseryName;
    private String GSTIN;
    private Double revenue;
    private Status status;
}
