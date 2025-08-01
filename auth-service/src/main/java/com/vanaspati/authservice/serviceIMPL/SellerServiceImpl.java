package com.vanaspati.authservice.serviceIMPL;

import com.vanaspati.authservice.dto.SellerDto;
import com.vanaspati.authservice.entity.Seller;
import com.vanaspati.authservice.enums.Status;
import com.vanaspati.authservice.repository.SellerRepository;
import com.vanaspati.authservice.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;

    @Override
    public String registerSeller(SellerDto sellerDto) {
        Seller seller = Seller.builder()
                .name(sellerDto.getName())
                .email(sellerDto.getEmail())
                .password(sellerDto.getPassword())
                .contact(sellerDto.getContact())
                .address(sellerDto.getAddress())
                .nurseryName(sellerDto.getNurseryName())
                .GSTIN(sellerDto.getGSTIN())
                .revenue(sellerDto.getRevenue() != null ? sellerDto.getRevenue() : 0.0)
                .status(sellerDto.getStatus() != null ? sellerDto.getStatus() : Status.UNVERIFIED) // default if null
                .build();

        sellerRepository.save(seller);
        return "Seller Registered Successfully";
    }

    @Override
    public String loginSeller(String email, String password) {
        return sellerRepository.findByEmailAndPassword(email, password)
                .map(seller -> "Login Success")
                .orElse("Invalid Credentials");
    }
}
