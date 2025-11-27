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

import dev.jernsth.webshop.entity.Category;
import dev.jernsth.webshop.repository.CategoryRepository;
import dev.jernsth.webshop.exception.EntityNotFoundException;
import dev.jernsth.webshop.exception.EntityNotFoundAdvice;

@RestController
@RequestMapping("/api")
public class CategoryController {
    private final CategoryRepository repository;

    public CategoryController(CategoryRepository repository){
        this.repository = repository;
    }  

    @GetMapping("/categories")
    List<Category> all() {
        return repository.findAll();
    }

    @PostMapping("/categories")
    Category newCategory(@RequestBody Category newCategory) {
        return repository.save(newCategory);
    }

    @GetMapping("/categories/{id}")
    Category one(@PathVariable Long id) {
        return repository.findById(id)
          .orElseThrow(() -> new EntityNotFoundException(id));
    }

    @PutMapping("/categories/{id}")
    Category replaceCategory(@RequestBody Category newCategory, @PathVariable Long id) {

        //see if category exists
        return repository.findById(id)
            //update if category exists
            .map(category -> {
              category.setName(newCategory.getName());
              category.setDescription(newCategory.getDescription());
              return repository.save(category);
            })
            //if category does not exist
            .orElseGet(() -> {
              //create new category  
              return repository.save(newCategory);
            });
    }

    @DeleteMapping("/categories/{id}")
    void deleteCategory(@PathVariable Long id) {
        repository.deleteById(id);
    }

}