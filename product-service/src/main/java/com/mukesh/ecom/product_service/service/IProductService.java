package com.mukesh.ecom.product_service.service;

import com.mukesh.ecom.product_service.dto.ProductRequestDto;
import com.mukesh.ecom.product_service.dto.ProductResponseDto;

import java.util.List;

public interface IProductService {

    public List<ProductResponseDto> getAllProducts();
    public ProductResponseDto getProductById(Long id);
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    public ProductResponseDto updateProduct(int id,ProductRequestDto productRequestDto);
    public void deleteProductById(Long id);

}
