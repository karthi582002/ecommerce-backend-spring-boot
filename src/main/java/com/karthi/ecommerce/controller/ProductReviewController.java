package com.karthi.ecommerce.controller;

import com.karthi.ecommerce.dto.ProductReviewDto;
import com.karthi.ecommerce.entity.ProductReview;
import com.karthi.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("api/product/reviews")
public class    ProductReviewController {
    @Autowired
    private ProductService productService;
    @PostMapping("/add")
    public ResponseEntity<Map<String,ProductReview>> addProductReview(@RequestBody @Valid ProductReviewDto productReviewDto) {
        ProductReview productReview = productService.addReview(productReviewDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("success",productReview));
    }
}
