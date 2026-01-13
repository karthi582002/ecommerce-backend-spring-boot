package com.karthi.ecommerce.seed;

import com.karthi.ecommerce.entity.Product;
import com.karthi.ecommerce.repository.ProductRepository;
import com.karthi.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class ProductSeeder implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            List<Product> demoProducts = List.of(
                    new Product(null, "Apple iPhone 15", 150000.0, "A17 Bionic chip with advanced computational photography", 4.8, "Appario Retail", 62, 432, "Flagship Phones", List.of("/products/1.jpeg")),
                    new Product(null, "Samsung Galaxy S24 Ultra", 139999.0, "Snapdragon 8 Gen 3 with professional-grade camera system", 4.7, "Samsung India", 48, 391, "Android Premium", List.of("/products/2.png")),
                    new Product(null, "OnePlus 12", 69999.0, "High-performance flagship with fast charging and fluid display", 4.6, "Cloudtail India", 134, 528, "Performance Phones", List.of("/products/3.png")),
                    new Product(null, "Google Pixel 8 Pro", 106999.0, "AI-driven photography with clean Android experience", 4.5, "Google Store", 37, 286, "AI Smartphones", List.of("/products/4.png")),
                    new Product(null, "Xiaomi 14 Pro", 79999.0, "Leica-powered optics with flagship Snapdragon processor", 4.4, "Mi India", 92, 347, "Camera Centric", List.of("/products/5.jpeg")),
                    new Product(null, "MacBook Air M2", 114990.0, "Lightweight laptop with efficient Apple silicon performance", 4.8, "Appario Retail", 28, 218, "Ultrabooks", List.of("/products/6.jpg")),
                    new Product(null, "Dell XPS 13", 124999.0, "Premium ultrabook with Intel Evo certification", 4.6, "Dell Official Store", 22, 153, "Business Laptops", List.of("/products/7.jpg")),
                    new Product(null, "Sony WH-1000XM5", 34990.0, "Adaptive noise cancellation with studio-quality sound", 4.7, "Sony Center", 168, 645, "Audio Gear", List.of("/products/8.jpg")),
                    new Product(null, "Apple Watch Series 9", 45999.0, "Advanced health monitoring with seamless iOS integration", 4.6, "Apple Store", 83, 427, "Smart Wearables", List.of("/products/9.png")),
                    new Product(null, "Logitech MX Master 3S", 9995.0, "Precision ergonomic mouse built for productivity workflows", 4.8, "Logitech India", 215, 1004, "Productivity Accessories",List.of("/products/10.jpg"))
            );
            productRepository.saveAll(demoProducts);
            System.out.println("Demo products added");
        }else{
            System.out.println("Found " + productRepository.count() + " products");
            System.out.println("No need to add any products");
        }
    }
}