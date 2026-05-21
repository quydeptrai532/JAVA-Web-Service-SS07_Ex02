package com.example.ex02.controller;

import com.example.ex02.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public String addProduct(@RequestParam String name) {
        try {
            return productService.addProduct(name);
        } catch (RuntimeException e) {
            // Bắt lỗi từ Aspect ném ra và trả về cho người dùng (Postman)
            return "LỖI: " + e.getMessage();
        }
    }
}