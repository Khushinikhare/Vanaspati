package com.vanaspati.authservice.service;

import com.vanaspati.authservice.dto.ProductDto;

import java.util.List;

public interface ProductService {
    List<ProductDto> getAllProducts();
    List<ProductDto> getProductsByCategory(String category);
    ProductDto getProductById(Long id);
    String addProduct(ProductDto dto);
}
