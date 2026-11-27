package com.example.commerce.app;

import com.example.commerce.catalog.Catalog;
import com.example.commerce.catalog.Category;
import com.example.commerce.catalog.Product;
import com.example.commerce.order.InMemoryOrderRepository;
import com.example.commerce.order.OrderRepository;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommerceConfiguration {

    @Bean
    Catalog catalog() {
        return new Catalog(List.of(
                new Product("BOOK-1", "Notebook", Category.STANDARD, 1299, 350),
                new Product("HEAD-1", "Headphones", Category.ELECTRONICS, 8999, 480),
                new Product("MUG-1", "Custom mug", Category.PERSONALIZED, 2499, 400)));
    }

    @Bean
    OrderRepository orderRepository() {
        return new InMemoryOrderRepository();
    }
}
