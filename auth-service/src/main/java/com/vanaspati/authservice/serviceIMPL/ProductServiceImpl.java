package com.vanaspati.authservice.serviceIMPL;

import com.vanaspati.authservice.dto.ProductDto;
import com.vanaspati.authservice.entity.Product;
import com.vanaspati.authservice.repository.ProductRepository;
import com.vanaspati.authservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getProductsByCategory(String category) {
        return productRepository.findByCategory(category).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        return convertToDto(product);
    }

    @Override
    public String addProduct(ProductDto dto) {
        Product product = Product.builder()
                .name(dto.getName())
                .category(dto.getCategory())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .imageUrl(dto.getImageUrl())
                .deliveryTime(dto.getDeliveryTime())
                .status(dto.getStatus())
                .sale(dto.getSale())
                .sellerId(dto.getSellerId())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        productRepository.save(product);
        return "Product Added Successfully";
    }

    // ✅ Helper method to convert entity -> DTO
    private ProductDto convertToDto(Product product) {
        return ProductDto.builder()
                .name(product.getName())
                .category(product.getCategory())
                .description(product.getDescription())
                .price(product.getPrice())
                .imageUrl(product.getImageUrl())
                .deliveryTime(product.getDeliveryTime())
                .status(product.getStatus())
                .sale(product.getSale())
                .sellerId(product.getSellerId())
                .build();
    }
}
