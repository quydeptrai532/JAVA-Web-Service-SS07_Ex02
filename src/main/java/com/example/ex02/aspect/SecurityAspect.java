package com.example.ex02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Giả lập user hiện tại chỉ là VIP, không phải ADMIN
    private String currentUserRole = "VIP";

    // Pointcut: Bắt tất cả các hàm bắt đầu bằng "add" trong ProductService
    @Before("execution(* com.example.ex02.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            // Ném ngoại lệ để ngắt ngay lập tức luồng chạy
            throw new RuntimeException("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");
        }
        System.out.println("Xác thực quyền ADMIN thành công. Đang tiếp tục...");
    }
}