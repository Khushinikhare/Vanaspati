package com.vanaspati.authservice.controller;

import com.vanaspati.authservice.dto.ProductDto;
import com.vanaspati.authservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductViewController {

    private final ProductService productService;

    // ✅ 1. Post endpoint comes first
    @PostMapping("/add")
    public Map<String, String> addProduct(@RequestBody ProductDto dto) {
        return Map.of("message", productService.addProduct(dto));
    }

    // ✅ 2. Get all or filter by category
    @GetMapping
    public List<ProductDto> getAllOrByCategory(@RequestParam(required = false) String category) {
        if (category != null) {
            return productService.getProductsByCategory(category);
        }
        return productService.getAllProducts();
    }

    // ✅ 3. Get product by ID — keep this at the end
    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}
