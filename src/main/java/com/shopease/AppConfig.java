package com.shopease;

import com.shopease.repository.FileProductRepository;
import com.shopease.repository.InMemoryProductRepository;
import com.shopease.repository.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@ComponentScan("com.shopease")
public class AppConfig {

    @Bean
    @Profile("default")
    public ProductRepository fileProductRepository() {
        return new FileProductRepository("products.csv");
    }

    @Bean
    @Profile("memory")
    public ProductRepository inMemoryProductRepository() {
        return new InMemoryProductRepository();
    }
}