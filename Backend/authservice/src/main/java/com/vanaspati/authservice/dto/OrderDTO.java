package com.vanaspati.authservice.dto;

import java.time.LocalDateTime;

import com.vanaspati.authservice.enums.Status;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private Integer productId;
    private Integer buyerId;
    private Integer sellerId;
    private Float total;
    private Status status;
    private LocalDateTime orderDate;
}
