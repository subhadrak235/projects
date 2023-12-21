package com.recipeeasy.recipe_service.model.embeddable;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data
public class RecipeCategoriesId implements Serializable {
    @Schema(description = "Recipe ID", example = "12")
    private Integer recipeId;
    @Schema(description = "Category ID", example = "12")
    private Integer categoryId;

}