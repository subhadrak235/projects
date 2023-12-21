package com.recipeeasy.recipe_service.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ingredients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Ingredients {
    @Id
    @Schema(description = "Ingredient ID", example = "12")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ingredientId;
    @Schema(description = "Ingredient Name", example = "Salt")
    private String ingredientName;
    @Schema(description = "Ingredient Image Url", example = "https://www.archanaskitchen.com/images/archanaskitchen/1-Author/swathynandhini/MUTTA_SALNA_RECIPE_1600.jpg")
    private String ingredientImageUrl;
}
