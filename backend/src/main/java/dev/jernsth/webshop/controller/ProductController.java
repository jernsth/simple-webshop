package dev.jernsth.webshop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.jernsth.webshop.entity.Product;
import dev.jernsth.webshop.repository.ProductRepository;
import dev.jernsth.webshop.exception.EntityNotFoundException;
import dev.jernsth.webshop.exception.EntityNotFoundAdvice;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final ProductRepository repository;

    public ProductController(ProductRepository repository){
        this.repository = repository;
    }

    @GetMapping("/products")
    List<Product> all() {
        return repository.findAll();
    }

    @PostMapping("/products")
    Product newProduct(@RequestBody Product newProduct) {
      return repository.save(newProduct);
    }    

    @GetMapping("/products/{id}")
    Product one(@PathVariable Long id) {
      return repository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException(id));
    }

    @PutMapping("/products/{id}")
    Product replaceProduct(@RequestBody Product newProduct, @PathVariable Long id) {

      return repository.findById(id)
        .map(product -> {
          product.setName(newProduct.getName());
          product.setDescription(newProduct.getDescription());
          product.setPrice(newProduct.getPrice());
          product.setCategory(newProduct.getCategory());
          return repository.save(product);
        })
        .orElseGet(() -> {
          return repository.save(newProduct);
        });
    }

    @DeleteMapping("/products/{id}")
    void deleteProduct(@PathVariable Long id) {
        repository.deleteById(id);
    }
}