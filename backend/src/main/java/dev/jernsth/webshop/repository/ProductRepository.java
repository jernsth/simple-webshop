package dev.jernsth.webshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.jernsth.webshop.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}