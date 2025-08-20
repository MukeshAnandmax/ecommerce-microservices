package com.mukesh.ecom.product_service.controller;

import com.mukesh.ecom.product_service.model.Category;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @GetMapping("/{categoryId}")
    public Category  getCategoryById(@PathVariable("categoryId") Long categoryId) {
        throw new RuntimeException();
    }
}
