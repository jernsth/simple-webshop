package dev.jernsth.webshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.jernsth.webshop.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}