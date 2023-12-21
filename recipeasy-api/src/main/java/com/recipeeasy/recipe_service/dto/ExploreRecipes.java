package com.recipeeasy.recipe_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ExploreRecipes {
        @Schema(description = "Recipe ID", example = "12")
        private Integer recipeId;
        @Schema(description = "Recipe Title", example = "Mutta Salna Recipe")
        private String recipeTitle;
        @Schema(description = "Image Url", example = "https://www.archanaskitchen.com/images/archanaskitchen/1-Author/swathynandhini/MUTTA_SALNA_RECIPE_1600.jpg")
        private String imageUrl;
        @Schema(description = "Difficulty Level", example = "1")
        private Integer difficultyLevel;
        @Schema(description = "Cooking Time", example = "Total in 35 M")
        private String cookingTime;
        @Schema(description = "Dietary Restriction", example = "Eggetarian")
        private String dietaryRestriction;
    }

