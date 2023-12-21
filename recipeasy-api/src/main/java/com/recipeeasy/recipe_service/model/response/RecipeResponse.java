package com.recipeeasy.recipe_service.model.response;

import com.recipeeasy.recipe_service.model.Recipes;
import lombok.Data;

import java.util.Optional;
@Data
public class RecipeResponse {
    private Optional<Recipes> recipeDetails;
    public RecipeResponse(Optional<Recipes> recipeDetails)
    {
        this.recipeDetails=recipeDetails;
    }
}
