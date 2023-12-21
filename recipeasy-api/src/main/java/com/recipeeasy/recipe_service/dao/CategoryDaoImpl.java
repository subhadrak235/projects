package com.recipeeasy.recipe_service.dao;

import com.recipeeasy.recipe_service.model.Categories;
import com.recipeeasy.recipe_service.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryDaoImpl implements CategoryDao{
    private CategoryRepository categoryRepository;
    @Autowired
    public CategoryDaoImpl(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }
    @Override
    public List<Categories> getAllCategories() {
        return categoryRepository.findAll();
    }
}
