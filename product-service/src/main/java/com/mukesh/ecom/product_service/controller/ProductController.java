package com.mukesh.ecom.product_service.controller;

import com.mukesh.ecom.product_service.dto.ProductRequestDto;
import com.mukesh.ecom.product_service.dto.ProductResponseDto;
import com.mukesh.ecom.product_service.dto.ResponseDto;
import com.mukesh.ecom.product_service.service.IProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products") // endpoint - /products
public class ProductController {


    private final IProductService productService;
    public ProductController(@Qualifier("fakestoreproductservice") IProductService productService) {
        this.productService = productService;
    }

    @GetMapping()
    public ResponseEntity<List<ProductResponseDto>>  getProducts() {
        List<ProductResponseDto> allProducts = productService.getAllProducts();
        return ResponseEntity.ok(allProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProduct(@PathVariable Long id) {
        ProductResponseDto productById = productService.getProductById(id);
        return ResponseEntity.ok(productById);
    }

    @PostMapping()
    public  ResponseEntity<ProductResponseDto> createProduct(@RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto product = productService.createProduct(productRequestDto);
        return  ResponseEntity.ok(product);
    }

    @PutMapping("/{id}")
    public  ResponseEntity<ProductResponseDto> updateProduct(@PathVariable int id,@RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto product = productService.updateProduct(id,productRequestDto);
        return  ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<ResponseDto> deleteProduct(@PathVariable Long id) {
        productService.deleteProductById(id);
        return  ResponseEntity.ok(new ResponseDto("200","Product deleted successfully"));
    }

}
