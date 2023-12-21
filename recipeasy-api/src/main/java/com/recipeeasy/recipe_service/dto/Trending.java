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
public  class Trending{
    @Schema(description = "Recipe ID", example = "12")
    private Integer recipeId;
    @Schema(description = "Recipe Title", example = "Mutta Salna Recipe")
    private String recipeTitle;
    @Schema(description = "Image Url", example = "https://www.archanaskitchen.com/images/archanaskitchen/1-Author/swathynandhini/MUTTA_SALNA_RECIPE_1600.jpg")
    private String imageUrl;
    @Schema(description = "Cooking Time", example = "Total in 35 M")
    private String cookingTime;
    @Schema(description = "Description", example = "\"Mutta Salna is a South Indian gravy that is served for parotta or chapathi. I always like the salna given for parotta in small Street side shops.")
    private String description;
    @Schema(description = "Servings", example = "1")
    private Integer servings;
    @Schema(description = "Calories Per Serving", example = "220")
    private Integer caloriesPerServing;
    @Schema(description = "Category Name", example = "Breakfast")
    private String categoryName;
    @Schema(description = "Cuisine", example = "South Indian Recipes")
    private String cuisine;
    @Schema(description = "Tag Name", example = "Whole-Turkey")
    private String tagName;
}
