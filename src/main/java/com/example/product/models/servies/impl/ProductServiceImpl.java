package com.example.product.models.servies.impl;

import com.example.product.exceptions.ResourceNotFoundException;
import com.example.product.models.dto.req.ProductRequestDTO;
import com.example.product.models.dto.response.ProductResponseDTO;
import com.example.product.models.entities.Product;
import com.example.product.models.mappers.ProductMapper;
import com.example.product.models.repositories.ProductRepository;
import com.example.product.models.servies.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDTO create(ProductRequestDTO request) {
        Product product = productMapper.toEntity(request);
        Product saved = productRepository.save(product);
        return productMapper.toResponseDTO(saved);
    }

    @Override
    public ProductResponseDTO getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return productMapper.toResponseDTO(product);
    }

    @Override
    public List<ProductResponseDTO> getAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponseDTO)
                .toList();
    }
}
