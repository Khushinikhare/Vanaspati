package com.vanaspati.authservice.serviceIMPL;

import com.vanaspati.authservice.dto.BuyerDto;
import com.vanaspati.authservice.entity.Buyer;
import com.vanaspati.authservice.repository.BuyerRepository;
import com.vanaspati.authservice.service.BuyerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuyerServiceImpl implements BuyerService {

    private final BuyerRepository buyerRepository;

    @Override
    public String registerBuyer(BuyerDto buyerDto) {
        Buyer buyer = Buyer.builder()
                .name(buyerDto.getName())
                .email(buyerDto.getEmail())
                .password(buyerDto.getPassword())
                .contact(buyerDto.getContact())
                .address(buyerDto.getAddress())
                .build();

        buyerRepository.save(buyer);
        return "Buyer Registered Successfully";
    }

    @Override
    public String loginBuyer(String email, String password) {
        return buyerRepository.findByEmailAndPassword(email, password)
                .map(b -> "Login Success")
                .orElse("Invalid Credentials");
    }


    @Override
    public BuyerDto getBuyerProfile(Long id) {
        Buyer buyer = buyerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        return BuyerDto.builder()
                .name(buyer.getName())
                .email(buyer.getEmail())
                .contact(buyer.getContact())
                .address(buyer.getAddress())
                .build();
    }

    @Override
    public String updateBuyerProfile(Long id, BuyerDto dto) {
        Buyer buyer = buyerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        buyer.setName(dto.getName());
        buyer.setContact(dto.getContact());
        buyer.setAddress(dto.getAddress());

        buyerRepository.save(buyer);
        return "Buyer profile updated";
    }



}
