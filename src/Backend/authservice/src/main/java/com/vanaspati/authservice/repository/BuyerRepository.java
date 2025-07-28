package com.vanaspati.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vanaspati.authservice.entity.Buyer;

public interface BuyerRepository extends JpaRepository<Buyer, Integer>{

}
