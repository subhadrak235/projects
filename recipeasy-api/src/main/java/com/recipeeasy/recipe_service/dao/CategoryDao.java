package com.recipeeasy.recipe_service.dao;

import com.recipeeasy.recipe_service.model.Categories;

import java.util.List;

public interface CategoryDao {
    List<Categories> getAllCategories();
}
