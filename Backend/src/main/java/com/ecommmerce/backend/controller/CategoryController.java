package com.ecommmerce.backend.controller;

import com.ecommmerce.backend.model.Category;
import com.ecommmerce.backend.service.CategoryService;
import com.ecommmerce.backend.service.CategoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/public/categories")
    public ResponseEntity<List<Category>> getAllCategories(){
        return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatus.OK);
    }

    @PostMapping("/public/categories")
    public ResponseEntity<String> createCategory(@RequestBody Category category){
        boolean status = categoryService.createCategory(category);
        if(status) return new ResponseEntity<>("Created Successfully", HttpStatus.OK);
        return new ResponseEntity<>("Check the Req-body", HttpStatus.CREATED);
    }

    @DeleteMapping("/public/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId){
        boolean status = categoryService.deleteCategory(categoryId);
        if(status) return new ResponseEntity<>("CategoryId: "+categoryId+ " deleted successfully", HttpStatus.OK);
        return new ResponseEntity<>("CategoryId: "+categoryId+ " not found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@PathVariable Long categoryId, @RequestBody Category category){
        boolean status = categoryService.updateCategory(categoryId, category);
        if(status) return new ResponseEntity<>("CategoryId: "+categoryId+ " updated successfully", HttpStatus.ACCEPTED);
        return new ResponseEntity<>("CategoryId: "+categoryId+ " not found", HttpStatus.NOT_FOUND);
    }
}
