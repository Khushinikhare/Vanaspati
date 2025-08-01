package com.vanaspati.authservice.controller;

import com.vanaspati.authservice.dto.SellerDto;
import com.vanaspati.authservice.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/seller")
@RequiredArgsConstructor
public class SellerController {

    private final SellerService sellerService;

    @PostMapping("/signup")
    public Map<String, String> registerSeller(@RequestBody SellerDto sellerDto) {
        String msg = sellerService.registerSeller(sellerDto);
        return Map.of("message", msg);
    }

    @PostMapping("/login")
    public Map<String, String> loginSeller(@RequestBody Map<String, String> credentials) {
        String msg = sellerService.loginSeller(credentials.get("email"), credentials.get("password"));
        return Map.of("message", msg);
    }
}
