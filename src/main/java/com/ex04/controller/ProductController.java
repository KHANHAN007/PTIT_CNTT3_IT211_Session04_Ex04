package com.ex04.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop", 15000000, 10));
        products.add(new Product("P002", "Mouse", 200000, 50));
        products.add(new Product("P003", "Keyboard", 500000, 30));
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    static class Product {
        private String productId;
        private String productName;
        private double price;
        private int quantity;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    static class MessageResponse {
        private String message;
    }

    @PutMapping("/products/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product request
    ){
        for(Product product : products){
            if(product.getProductId().equals(productId)){
                product.setProductName(request.getProductName());
                product.setPrice(request.getPrice());
                product.setQuantity(request.getQuantity());
                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.status(404).body(new MessageResponse("Product not found"));
    }

    @DeleteMapping("/products/{productId}")
    public ResponseEntity<MessageResponse> deleteProduct(
            @PathVariable String productId
    ) {
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getProductId().equals(productId)) {
                iterator.remove();
                return ResponseEntity.ok(new MessageResponse("Xóa sản phẩm thành công với id: " + productId));
            }
        }
        return ResponseEntity.status(404).body(new MessageResponse("Không tìm thấy sản phẩm có id: " + productId));
    }
}
