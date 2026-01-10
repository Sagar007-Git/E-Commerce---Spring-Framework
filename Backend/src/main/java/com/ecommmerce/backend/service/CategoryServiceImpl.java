package com.ecommmerce.backend.service;

import com.ecommmerce.backend.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    private List<Category> categoryList = new ArrayList<>();
    private Long nextId = 1L;
    @Override
    public List<Category> getAllCategories() {
        return categoryList;
    }

    @Override
    public boolean createCategory(Category category) {
        category.setCategoryId(nextId++);
       return categoryList.add(category);
    }

    @Override
    public boolean deleteCategory(Long categoryId) {
        return categoryList.removeIf((category -> category.getCategoryId().equals(categoryId)));
    }

    @Override
    public boolean updateCategory(Long categoryId, Category updateCategory) {
        for(Category category : categoryList){
            if(category.getCategoryId().equals(categoryId)){
                category.setCategoryName(updateCategory.getCategoryName());
                return true;
            }
        }
        return false;
    }


}
