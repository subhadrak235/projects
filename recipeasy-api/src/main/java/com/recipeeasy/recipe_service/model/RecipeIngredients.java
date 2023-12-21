package com.recipeeasy.recipe_service.model;

import com.recipeeasy.recipe_service.model.embeddable.RecipeIngredientsId;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="recipe_ingredients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RecipeIngredients {
    @EmbeddedId
    private RecipeIngredientsId id;

    @ManyToOne
    @JoinColumn(name = "ingredientId", referencedColumnName = "ingredientId", insertable = false, updatable = false)
    private Ingredients ingredients;
    @Schema(description = "Quantity", example = "1/2")
    private String quantity;
    @Schema(description = "Unit", example = "tea spoon")
    private String unit;
}
