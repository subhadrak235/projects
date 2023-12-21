package com.recipeeasy.recipe_service.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Healthy
{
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
    @Schema(description = "Users First Name", example = "Supraja")
    private String firstName;
    @Schema(description = "Creation Date", example = "2023-07-26T06:08:07.127+00:00")
    private Timestamp creationDate;
}
