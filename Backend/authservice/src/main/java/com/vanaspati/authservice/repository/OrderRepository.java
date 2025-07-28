package com.vanaspati.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vanaspati.authservice.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {

}
