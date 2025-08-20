package com.mukesh.ecom.product_service.service.impl;

import com.mukesh.ecom.product_service.dto.FakeStoreProductResponseDto;
import com.mukesh.ecom.product_service.dto.FakeStoreProductRequestDto;
import com.mukesh.ecom.product_service.dto.ProductRequestDto;
import com.mukesh.ecom.product_service.dto.ProductResponseDto;
import com.mukesh.ecom.product_service.exception.ProductNotFoundException;
import com.mukesh.ecom.product_service.service.IProductService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import static com.mukesh.ecom.product_service.mapper.ProductMapper.fakeStroreProductResponseDtoToProductResponseDto;
import static com.mukesh.ecom.product_service.mapper.ProductMapper.productRequestDtoToFakeStoreProductRequestDto;

import java.util.Arrays;
import java.util.List;

@Service("fakestoreproductservice")
public class FakeStoreProductService implements IProductService {

    private final RestTemplate restTemplate;

    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    @Override
    public List<ProductResponseDto> getAllProducts() {

        ResponseEntity<FakeStoreProductResponseDto[]> forEntity = restTemplate.getForEntity(
                "https://fakestoreapi.com/products/", FakeStoreProductResponseDto[].class);

        FakeStoreProductResponseDto[] fakeStoreProductDtoArray = forEntity.getBody();
        if (fakeStoreProductDtoArray == null) {
            throw new ProductNotFoundException("Product not found");
        }

        return Arrays.stream(fakeStoreProductDtoArray)
                .map(
                        fakeStoreProduct -> fakeStroreProductResponseDtoToProductResponseDto(fakeStoreProduct, new ProductResponseDto())
                ).toList();
    }

    @Override
    public ProductResponseDto getProductById(Long id) {

        ResponseEntity<FakeStoreProductResponseDto> responseEntity =
                restTemplate.getForEntity(
                        "https://fakestoreapi.com/products/" + id,
                        FakeStoreProductResponseDto.class
                );
        FakeStoreProductResponseDto fakeStoreProductDto = responseEntity.getBody();
        if (fakeStoreProductDto == null) {
            throw new ProductNotFoundException("Product not found with this Id");
        }
        return fakeStroreProductResponseDtoToProductResponseDto(fakeStoreProductDto, new ProductResponseDto());

    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {

        String url = "https://fakestoreapi.com/products/";
        FakeStoreProductRequestDto fakeStoreProductRequestDto = productRequestDtoToFakeStoreProductRequestDto(productRequestDto, new FakeStoreProductRequestDto());
        ResponseEntity<FakeStoreProductResponseDto> fakeStoreProductResponseDtoResponseEntity = restTemplate.postForEntity(url, fakeStoreProductRequestDto, FakeStoreProductResponseDto.class);
        FakeStoreProductResponseDto fakeStoreProductResponseDto = fakeStoreProductResponseDtoResponseEntity.getBody();
        if (fakeStoreProductResponseDto == null) {
            throw new ProductNotFoundException("Product not created");
        }
        return fakeStroreProductResponseDtoToProductResponseDto(fakeStoreProductResponseDto, new ProductResponseDto());

    }

    @Override
    public ProductResponseDto updateProduct(int id,ProductRequestDto productRequestDto) {

        String url = "https://fakestoreapi.com/products/" + id;
        FakeStoreProductRequestDto fakeStoreProductRequestDto = productRequestDtoToFakeStoreProductRequestDto(productRequestDto, new FakeStoreProductRequestDto());

        HttpEntity<FakeStoreProductRequestDto> request = new HttpEntity<>(fakeStoreProductRequestDto);
        ResponseEntity<FakeStoreProductResponseDto> fakeStoreProductResponseDtoResponseEntity = restTemplate.exchange(url, HttpMethod.PUT, request, FakeStoreProductResponseDto.class);
        FakeStoreProductResponseDto fakeStoreProductResponseDto = fakeStoreProductResponseDtoResponseEntity.getBody();
        if (fakeStoreProductResponseDto == null) {
            throw new ProductNotFoundException("Product not updated with this Id");
        }

        return fakeStroreProductResponseDtoToProductResponseDto(fakeStoreProductResponseDto, new ProductResponseDto());

    }

    @Override
    public void deleteProductById(Long id) {

        restTemplate.delete("https://fakestoreapi.com/products/" + id);

    }
}
