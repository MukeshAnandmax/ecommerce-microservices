package com.mukesh.ecom.product_service.mapper;

import com.mukesh.ecom.product_service.dto.FakeStoreProductRequestDto;
import com.mukesh.ecom.product_service.dto.FakeStoreProductResponseDto;
import com.mukesh.ecom.product_service.dto.ProductRequestDto;
import com.mukesh.ecom.product_service.dto.ProductResponseDto;
import com.mukesh.ecom.product_service.model.Category;

public class ProductMapper {

    public static ProductResponseDto fakeStroreProductResponseDtoToProductResponseDto(FakeStoreProductResponseDto fakeStoreProductDto, ProductResponseDto productResponseDto){

        productResponseDto.setId(fakeStoreProductDto.getId());
        productResponseDto.setTitle(fakeStoreProductDto.getTitle());
        productResponseDto.setDescription(fakeStoreProductDto.getDescription());
        productResponseDto.setPrice(fakeStoreProductDto.getPrice());
        productResponseDto.setImageUrl(fakeStoreProductDto.getImage());
        Category category = new Category();
        category.setTitle(fakeStoreProductDto.getCategory());
        productResponseDto.setCategory(category);

        return productResponseDto;
    }

    public static FakeStoreProductRequestDto productRequestDtoToFakeStoreProductRequestDto(ProductRequestDto productRequestDto, FakeStoreProductRequestDto fakeStoreProductRequestDto){
        fakeStoreProductRequestDto.setTitle(productRequestDto.getTitle());
        fakeStoreProductRequestDto.setDescription(productRequestDto.getDescription());
        fakeStoreProductRequestDto.setPrice(productRequestDto.getPrice());
        fakeStoreProductRequestDto.setImage(productRequestDto.getImageUrl());
        if (productRequestDto.getCategory() == null) {
            fakeStoreProductRequestDto.setCategory("null");
        }else {
            fakeStoreProductRequestDto.setCategory(productRequestDto.getCategory().getTitle());
        }
        return fakeStoreProductRequestDto;
    }


}
