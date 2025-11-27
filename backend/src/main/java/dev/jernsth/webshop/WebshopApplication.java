package dev.jernsth.webshop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import dev.jernsth.webshop.entity.Product;
import dev.jernsth.webshop.entity.Category;
import dev.jernsth.webshop.repository.ProductRepository;
import dev.jernsth.webshop.repository.CategoryRepository;

@SpringBootApplication
public class WebshopApplication {

    private static final Logger logger = LoggerFactory.getLogger(WebshopApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(WebshopApplication.class);
    }

    @Bean
    public CommandLineRunner demo(ProductRepository productRepository, CategoryRepository categoryRepository) {
        return (args) -> {
            // initialize categories
            Category electronics = new Category("Electronics", "Devices and gadgets");
            categoryRepository.save(electronics);

            // save a couple of products
            productRepository.save(new Product("Laptop", "A high performance laptop", 1200.00,  electronics));
            productRepository.save(new Product("Smartphone", "A latest model smartphone", 800.00,  electronics));
            productRepository.save(new Product("Headphones", "Noise cancelling headphones", 200.00,  electronics));
        };
    }
}