package com.vanaspati.authservice.controller;

import com.vanaspati.authservice.dto.BuyerDto;
import com.vanaspati.authservice.service.BuyerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/buyer")
@RequiredArgsConstructor
public class BuyerController {

    private final BuyerService buyerService;

    @PostMapping("/signup")
    public Map<String, String> registerBuyer(@RequestBody BuyerDto buyerDto) {
        String msg = buyerService.registerBuyer(buyerDto);
        return Map.of("message", msg);
    }

    @PostMapping("/login")
    public Map<String, String> loginBuyer(@RequestBody Map<String, String> credentials) {
        String msg = buyerService.loginBuyer(credentials.get("email"), credentials.get("password"));
        return Map.of("message", msg);
    }


    @GetMapping("/profile/{id}")
    public BuyerDto getBuyerProfile(@PathVariable Long id) {
        return buyerService.getBuyerProfile(id);
    }

    @PutMapping("/profile/{id}")
    public Map<String, String> updateProfile(@PathVariable Long id, @RequestBody BuyerDto buyerDto) {
        return Map.of("message", buyerService.updateBuyerProfile(id, buyerDto));
    }
}
