package com.example.ex02.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public String addProduct(String productName) {
        // Hàm này sẽ không được chạy nếu Aspect ném ra Exception
        System.out.println("SERVICE: Đã thêm sản phẩm [" + productName + "] vào cơ sở dữ liệu.");
        return "Thêm thành công: " + productName;
    }
}