package com.example.product.models.servies;

import com.example.product.models.dto.req.ProductRequestDTO;
import com.example.product.models.dto.response.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO create(ProductRequestDTO request);
    ProductResponseDTO getById(Long id);
    List<ProductResponseDTO> getAll();
}
