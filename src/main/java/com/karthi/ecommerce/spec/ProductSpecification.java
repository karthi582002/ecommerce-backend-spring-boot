package com.karthi.ecommerce.spec;

import com.karthi.ecommerce.entity.Product;
import jdk.jfr.Category;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {
    static public Specification<Product> hasCategory(String category) {
        return ((root, query, criteriaBuilder) -> category == null ? null :
                criteriaBuilder.equal(root.get("category"), category));
    };

    public static Specification<Product> hasMinPrice(Double minPrice) {
        return ((root, query, criteriaBuilder) ->
                minPrice == null ? criteriaBuilder.conjunction() :
                        criteriaBuilder.greaterThanOrEqualTo(root.get("price"),minPrice));
    }

    public static Specification<Product> hasMaxPrice(Double maxPrice) {
        return ((root, query, criteriaBuilder) ->
                maxPrice == null ? criteriaBuilder.conjunction() :
                        criteriaBuilder.lessThanOrEqualTo(root.get("price"),maxPrice));

    }

    public static Specification<Product> priceBetween(Double minPrice, Double maxPrice) {
        return ((root, query, criteriaBuilder) ->{
            if (minPrice == null && maxPrice == null) return criteriaBuilder.conjunction();
            if (minPrice == null ) return criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice);
            if (maxPrice == null ) return criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice);
            return criteriaBuilder.between(root.get("price"), minPrice, maxPrice);

        });
    }

    public static Specification<Product> hasKeyWord(String keyword) {
        return ((root, query, criteriaBuilder) -> {
               if(keyword == null || keyword.isBlank()) {
                   return criteriaBuilder.conjunction();
               }
               String pattern = "%" + keyword.toLowerCase() + "%";
               return criteriaBuilder.or(
                       criteriaBuilder.like(criteriaBuilder.lower(root.get("name")),pattern),
                       criteriaBuilder.like(criteriaBuilder.lower(root.get("description")),pattern)
               );
        });
    }

    public static Specification<Product> hasRatings(Double rating) {
        return ((root, query, criteriaBuilder) -> {
            if(rating == null) return criteriaBuilder.conjunction();
            return criteriaBuilder.greaterThanOrEqualTo(root.get("rating"), rating);
        });
    }
}
