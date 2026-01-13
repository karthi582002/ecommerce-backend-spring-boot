package com.karthi.ecommerce.controller;
import com.karthi.ecommerce.entity.Product;
import com.karthi.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping
    public ResponseEntity<Map<String, Object>> getProduct(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue = "5") int size ) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.getAllProducts(page,size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.getProductById(id));
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam(required = false) String category, @RequestParam(required = false) Double minPrice, @RequestParam(required = false) Double maxPrice, @RequestParam(required = false) String keyword,@RequestParam(required = false) Double rating) {
        return productService.searchProducts(category,minPrice,maxPrice,keyword,rating);
    }
}
