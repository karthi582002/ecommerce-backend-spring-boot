package com.karthi.ecommerce.service;
import com.karthi.ecommerce.dto.ProductDto;
import com.karthi.ecommerce.dto.ProductImageDto;
import com.karthi.ecommerce.dto.ProductReviewDto;
import com.karthi.ecommerce.entity.Product;
import com.karthi.ecommerce.entity.ProductReview;
import com.karthi.ecommerce.repository.ProductRepository;
import com.karthi.ecommerce.repository.ProductReviewRepository;
import com.karthi.ecommerce.spec.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductReviewRepository productReviewRepository;

    public Map<String,Object> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageable);
        List<ProductDto> productsDto =  products.stream().map(this::convertToDto).collect(Collectors.toList());
        Map<String, Object> response = new HashMap<>();
        response.put("products",productsDto);
        response.put("totalProducts",products.getTotalElements());
        response.put("totalPages", products.getTotalPages());
        response.put("currentPage", page);
        return response;
    }

    public ProductDto convertToDto(Product product) {

        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setCategory(product.getCategory());
        dto.setRating(product.getRating());
        dto.setSeller(product.getSeller());
        dto.setStock(product.getStock());
        dto.setNumOfReviews(product.getNumOfReviews());

//        dto.setReviews(product.getReviews());
         List<ProductReviewDto> reviewsDto = product.getReviews().stream().map(review ->{
                ProductReviewDto productReview = new ProductReviewDto();
                productReview.setProductId(review.getProduct().getId());
                productReview.setComment(review.getComment());
                productReview.setRating(review.getRating());
                return productReview;
                }).collect(Collectors.toList());
        dto.setReviews(reviewsDto);

        List<ProductImageDto> imageDtos = product.getImages().stream().map(image ->{
            ProductImageDto productImageDto = new ProductImageDto();
            productImageDto.setUrl(image.getPublicId());
            return productImageDto;
        }).collect(Collectors.toList());
        dto.setImages(imageDtos);
        return dto;
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public List<Product> searchProducts(String category, Double minPrice, Double maxPrice, String keyword,Double rating) {
        Specification<Product> spec = Specification.where(ProductSpecification.hasCategory(category))
//                .and(ProductSpecification.hasMinPrice(minPrice))
//                .and(ProductSpecification.hasMaxPrice(maxPrice))
                .and(ProductSpecification.priceBetween(minPrice, maxPrice))
                .and(ProductSpecification.hasKeyWord(keyword))
                .and(ProductSpecification.hasRatings(rating))
                ;

        return productRepository.findAll(spec);
    }

    public ProductReview addReview(ProductReviewDto productReviewDto) {
        System.out.println(productReviewDto);
        Product product = productRepository.findById(productReviewDto.getProductId()).orElseThrow(() -> new RuntimeException("Product not found with id: " + productReviewDto.getProductId()));
        ProductReview productReview = new ProductReview();
        productReview.setComment(productReviewDto.getComment());
        productReview.setRating(productReviewDto.getRating());
        productReview.setProduct(product);
        return productReviewRepository.save(productReview);
    }
}


