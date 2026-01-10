package com.ecommmerce.backend.service;

import com.ecommmerce.backend.model.Category;

import java.util.ArrayList;
import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    boolean createCategory(Category category);

    boolean deleteCategory(Long categoryId);

    boolean updateCategory(Long categoryId, Category category);
}
