package com.session02_bai1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products") // Cấu hình chuẩn tắc, gom nhóm quản lý URL dễ dàng hơn
public class ProductController {
    
    public static class Product {
        private String id; 
        private String name; 
        private double price;
        
        public Product(String id, String name, double price) { 
            this.id = id; 
            this.name = name; 
            this.price = price; 
        }
        
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }

    @GetMapping("/hot-products")
    public List<Product> getHotProducts() { // Sửa đổi kiểu trả về thành List<Product>
        List<Product> products = new ArrayList<>();
        products.add(new Product("HP001", "Áo thun 'Code is Life'", 199.000));
        products.add(new Product("HP002", "Móc khóa 'Bug Free'", 99.000));
        
        // Trả về đối tượng trực tiếp để Spring Boot tự động Serialize (chuyển đổi) ra JSON
        return products; 
    }
}
