package com.recipeeasy.recipe_service.repository;


import com.recipeeasy.recipe_service.model.RecipeIngredients;
import com.recipeeasy.recipe_service.model.embeddable.RecipeIngredientsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecipeIngredientRepository extends JpaRepository<RecipeIngredients, RecipeIngredientsId> {

}
