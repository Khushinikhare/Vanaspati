package com.vanaspati.authservice.service.impl;

import com.vanaspati.authservice.dto.OrderDTO;
import com.vanaspati.authservice.dto.OrderResponseDTO;
import com.vanaspati.authservice.entity.*;
import com.vanaspati.authservice.repository.*;
import com.vanaspati.authservice.service.OrderService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final BuyerRepository buyerRepo;
    private final SellerRepository sellerRepo;

    private OrderResponseDTO mapToDto(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setProductId(order.getProduct().getId());
        dto.setBuyerId(order.getBuyer().getId());
        dto.setSellerId(order.getSeller().getId());
        dto.setTotal(order.getTotal());
        dto.setStatus(order.getStatus().name());
        dto.setOrderDate(order.getOrderDate());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());
        return dto;
    }

    @Override
    public OrderResponseDTO createOrder(OrderDTO dto) {
        Order order = Order.builder()
            .product(productRepo.findById(dto.getProductId()).orElseThrow())
            .buyer(buyerRepo.findById(dto.getBuyerId()).orElseThrow())
            .seller(sellerRepo.findById(dto.getSellerId()).orElseThrow())
            .total(dto.getTotal())
            .status(dto.getStatus())
            .orderDate(dto.getOrderDate())
            .build();
        return mapToDto(orderRepo.save(order));
    }

    @Override
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public OrderResponseDTO getOrderById(Integer id) {
        return mapToDto(orderRepo.findById(id).orElseThrow());
    }

    @Override
    public OrderResponseDTO updateOrder(Integer id, OrderDTO dto) {
        Order order = orderRepo.findById(id).orElseThrow();
        order.setProduct(productRepo.findById(dto.getProductId()).orElseThrow());
        order.setBuyer(buyerRepo.findById(dto.getBuyerId()).orElseThrow());
        order.setSeller(sellerRepo.findById(dto.getSellerId()).orElseThrow());
        order.setTotal(dto.getTotal());
        order.setStatus(dto.getStatus());
        order.setOrderDate(dto.getOrderDate());
        return mapToDto(orderRepo.save(order));
    }

    @Override
    public void deleteOrder(Integer id) {
        orderRepo.deleteById(id);
    }
}
