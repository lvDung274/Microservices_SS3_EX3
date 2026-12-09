package com.example.product.models.mappers;

import com.example.product.models.dto.req.ProductRequestDTO;
import com.example.product.models.dto.response.ProductResponseDTO;
import com.example.product.models.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toResponseDTO(Product product);

    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductRequestDTO request);
}
