package com.ecommmerce.backend.service;

import com.ecommmerce.backend.model.Category;
import com.ecommmerce.backend.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;


@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    private CategoryRepository categoryRepository;
    
    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public boolean createCategory(Category category) {
        if(category==null) return false;
        categoryRepository.save(category);
        return true;
    }

    @Override
    public boolean deleteCategory(Long categoryId) {
        List<Category> list = categoryRepository.findAll();
        Category category = list.stream()
                            .filter(c -> c.getCategoryId().equals(categoryId))
                            .findFirst()
                            .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));

        categoryRepository.delete(category);
        return true;

    }

    @Override
    public boolean updateCategory(Long categoryId, Category updateCategory) {
        for(Category category : categoryRepository.findAll()){
            if(category.getCategoryId().equals(categoryId)){
                category.setCategoryName(updateCategory.getCategoryName());
                return true;
            }
        }
        return false;
    }


}
