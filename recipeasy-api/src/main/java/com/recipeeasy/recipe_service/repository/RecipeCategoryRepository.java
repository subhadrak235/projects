package com.recipeeasy.recipe_service.repository;

import com.recipeeasy.recipe_service.model.RecipeCategories;
import com.recipeeasy.recipe_service.model.embeddable.RecipeCategoriesId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecipeCategoryRepository extends JpaRepository<RecipeCategories, RecipeCategoriesId> {
}
