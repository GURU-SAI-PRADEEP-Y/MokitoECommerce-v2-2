package com.cts.ecommerce.mapper;

import com.cts.ecommerce.dto.ProductRequest;
import com.cts.ecommerce.dto.ProductResponse;
import com.cts.ecommerce.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    
    // Map Product → ProductResponse
    ProductResponse toDto(Product product);
    
    // Map ProductRequest → Product
    Product toEntity(ProductRequest productRequest);
    
    // Update existing Product with ProductRequest data
    void updateEntity(ProductRequest productRequest, @MappingTarget Product product);
}
