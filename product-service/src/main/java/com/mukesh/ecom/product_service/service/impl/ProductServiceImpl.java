package com.mukesh.ecom.product_service.service.impl;

import com.mukesh.ecom.product_service.dto.ProductRequestDto;
import com.mukesh.ecom.product_service.dto.ProductResponseDto;
import com.mukesh.ecom.product_service.service.IProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements IProductService {
    @Override
    public List<ProductResponseDto> getAllProducts() {
        return List.of();
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        return null;
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        return null;
    }

    @Override
    public ProductResponseDto updateProduct(int id, ProductRequestDto productRequestDto) {
        return null;
    }

    @Override
    public void deleteProductById(Long id) {

    }
}
