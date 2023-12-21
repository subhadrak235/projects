package com.recipeeasy.recipe_service.dao;

import com.recipeeasy.recipe_service.dto.*;
import com.recipeeasy.recipe_service.model.Recipes;

import java.util.List;
import java.util.Optional;

public interface RecipeDao {
    Recipes getRecipeById(int recipeId);
    void saveRecipe(Recipes recipe);
    Boolean existsByRecipeTitle(String recipeTitle);
    List<Recipes> getAllRecipes();
    List<RecipeBox> getRecipeBox();
    List<RecipeBox> getExploreMore();
    List<RecipeBox> getHoliday();
    Optional<Healthy> getHealthy();
    List<Trending> getTrending();
    Optional<RecipeDay> getRecipeDay(int categoryId);
    List<ExploreRecipes> getExploreRecipes(int categoryId);

}
