package com.vanaspati.authservice.service;

import com.vanaspati.authservice.entity.Order;
import java.util.List;

public interface OrderService {
    List<Order> getOrdersByBuyer(Long buyerId);
}
