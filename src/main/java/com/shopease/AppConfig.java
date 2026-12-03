package com.shopease;

import com.shopease.repository.FileProductRepository;
import com.shopease.repository.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.shopease")
public class AppConfig {

    @Bean
    public ProductRepository productRepository() {
        return new FileProductRepository("products.csv");
    }
}