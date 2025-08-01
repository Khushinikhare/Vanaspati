package com.vanaspati.authservice.serviceIMPL;

import com.vanaspati.authservice.entity.Order;
import com.vanaspati.authservice.repository.OrderRepository;
import com.vanaspati.authservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public List<Order> getOrdersByBuyer(Long buyerId) {
        return orderRepository.findByBuyerId(buyerId);
    }
}
