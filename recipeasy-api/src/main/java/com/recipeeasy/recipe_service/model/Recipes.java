package com.recipeeasy.recipe_service.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.recipeeasy.user_service.model.Users;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "recipes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Recipes {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Schema(description = "Recipe ID", example = "12")
        private Integer recipeId;
        @Schema(description = "Recipe Title", example = "Mutta Salna Recipe")
        private String recipeTitle;
        @Schema(description = "Description", example = "\"Mutta Salna is a South Indian gravy that is served for parotta or chapathi. I always like the salna given for parotta in small Street side shops.")
        private String description;
        @Schema(description = "Preparation Steps", example = "To begin making the Mutta Salna recipe, let us first make the masala. Heat oil in a heavy bottomed pan, add fennel seeds, pepper, cinnamon, cloves and star anise. Let it cook for a minute.Add garlic and saute until it changes color.Add onion and saute until it turns translucent.")
        private String preparationSteps;
        @Schema(description = "Cooking Time", example = "Total in 35 M")
        private String cookingTime;
        @Schema(description = "Servings", example = "1")
        private Integer servings;
        @Schema(description = "Difficulty Level", example = "3")
        private Integer difficultyLevel;
        @Schema(description = "Average Rating", example = "5.0")
        private Float averageRating;
        @Schema(description = "Creation Date", example = "2023-07-26T06:08:07.127+00:00")
        private Timestamp creationDate;
        @Schema(description = "Last Modified Date", example = "2023-07-26T06:08:07.127+00:00")
        private Timestamp lastModifiedDate;
        @Schema(description = "Calories Per Serving", example = "220")
        private Integer caloriesPerServing;
        @Schema(description = "Dietary Restriction", example = "Eggetarian")
        private String dietaryRestriction;
        @Schema(description = "Cuisine", example = "South Indian Recipes")
        private String cuisine;
        @Schema(description = "Additional Info", example = "Very Yummy Recipe")
        private String additionalInfo;

        @ManyToOne
        @JoinColumn(name = "userId", referencedColumnName = "userId")
        private Users users;

        @OneToMany
        @JoinColumn(name = "recipeId")
        private List<RecipeIngredients> recipeIngredients;

        @OneToMany
        @JoinColumn(name = "recipeId", referencedColumnName = "recipeId")
        private List<RecipeCategories> recipeCategories;

        @OneToMany(mappedBy = "recipes")
        @JsonManagedReference
        private List<Reviews> reviews;

        @OneToMany
        @JoinColumn(name = "recipeId", referencedColumnName = "recipeId")
        private List<RecipeImages> recipeImages;

        @OneToMany
        @JoinColumn(name = "recipeId", referencedColumnName = "recipeId")
        private List<RecipeTags> recipeTags;
}
