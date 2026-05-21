package org.example.session05.bt3.config;

import org.example.session05.bt3.entity.Product;
import org.example.session05.bt3.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("dataInitializerBt3")
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabaseBt3(ProductRepository repository) {
        return args -> {
            repository.save(new Product(null, "Sản phẩm mẫu 1", 10000.0));
            repository.save(new Product(null, "Sản phẩm mẫu 2", 20000.0));
            repository.save(new Product(null, "Sản phẩm mẫu 3", 30000.0));
        };
    }
}
