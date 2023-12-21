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
public class Review {
    @Schema(description = "Recipe ID", example = "12")
    private Integer recipeId;
    @Schema(description = "Review ID", example = "12")
    private Integer reviewId;
    @Schema(description = "Rating", example = "4.98")
    private Float rating;
    @Schema(description = "Review Text", example = "Very Good")
    private String reviewText;
    @Schema(description = "Creation Date", example = "2023-07-26T06:08:07.127+00:00")
    private Timestamp creationDate;
    @Schema(description = "User ID", example = "12")
    private Integer userId;

}
