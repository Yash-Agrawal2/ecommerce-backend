package com.yashagrawal.ecommerce.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.yashagrawal.ecommerce.repository.ProductRepository;
import com.yashagrawal.ecommerce.entity.Product;
import com.yashagrawal.ecommerce.dto.*;

@Service
@RequiredArgsConstructor

public class ProductService {
    private final ProductRepository productRepository;

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    public ProductResponse createProduct(ProductRequest request) {

    Product product = Product.builder()
            .name(request.getName())
            .description(request.getDescription())
            .price(request.getPrice())
            .quantity(request.getQuantity())
            .build();

    Product saved = productRepository.save(product);

    return ProductResponse.builder()
            .id(saved.getId())
            .name(saved.getName())
            .description(saved.getDescription())
            .price(saved.getPrice())
            .quantity(saved.getQuantity())
            .build();
}


    public List<ProductResponse> getAllProducts() {
    return productRepository.findAll()
            .stream()
            .map(product -> ProductResponse.builder()
                    .id(product.getId())
                    .name(product.getName())
                    .description(product.getDescription())
                    .price(product.getPrice())
                    .quantity(product.getQuantity())
                    .build())
            .toList();
    }
}
