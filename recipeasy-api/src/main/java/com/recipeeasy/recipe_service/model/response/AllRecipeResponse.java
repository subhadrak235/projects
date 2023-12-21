package com.recipeeasy.recipe_service.model.response;

import com.recipeeasy.recipe_service.model.Recipes;
import lombok.Data;

import java.util.List;
@Data
public class AllRecipeResponse {
        private List<Recipes> recipes;
        public AllRecipeResponse(List<Recipes> recipes)
        {
            this.recipes = recipes;
        }
}
