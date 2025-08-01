package com.vanaspati.authservice.service;

import com.vanaspati.authservice.dto.SellerDto;

public interface SellerService {
    String registerSeller(SellerDto sellerDto);
    String loginSeller(String email, String password);
}
