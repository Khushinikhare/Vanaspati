package com.vanaspati.authservice.service;

import java.util.List;

import com.vanaspati.authservice.dto.OrderDTO;
import com.vanaspati.authservice.dto.OrderResponseDTO;

public interface OrderService {
    OrderResponseDTO createOrder(OrderDTO dto);
    List<OrderResponseDTO> getAllOrders();
    OrderResponseDTO getOrderById(Integer id);
    OrderResponseDTO updateOrder(Integer id, OrderDTO dto);
    void deleteOrder(Integer id);
}
