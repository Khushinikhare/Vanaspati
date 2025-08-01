package com.vanaspati.authservice.service;

import com.vanaspati.authservice.dto.BuyerDto;

public interface BuyerService {
    String registerBuyer(BuyerDto buyerDto);
    String loginBuyer(String email, String password);
    BuyerDto getBuyerProfile(Long id);
    String updateBuyerProfile(Long id, BuyerDto buyerDto);
}
