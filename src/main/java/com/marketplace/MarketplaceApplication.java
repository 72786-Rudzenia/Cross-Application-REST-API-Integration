package com.marketplace;

import com.marketplace.model.Product;
import com.marketplace.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MarketplaceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarketplaceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                Product p1 = new Product();
                p1.setName("USB-C Cable");
                p1.setDescription("1m braided cable");
                p1.setPrice(9.99);
                p1.setCategory("Electronics");

                Product p2 = new Product();
                p2.setName("Desk Lamp");
                p2.setDescription("Warm LED lamp");
                p2.setPrice(29.5);
                p2.setCategory("Home");

                productRepository.save(p1);
                productRepository.save(p2);
            }
        };
    }
}