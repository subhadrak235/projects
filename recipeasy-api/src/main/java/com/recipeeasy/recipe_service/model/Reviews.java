package com.recipeeasy.recipe_service.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.recipeeasy.user_service.model.Users;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Reviews {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Review ID", example = "12")
    private Integer reviewId;
    @Schema(description = "Rating", example = "5.8")
    private Float rating;
    @Schema(description = "Review Text", example = "Very Nice")
    private String reviewText;
    @Schema(description = "Creation Date", example = "2023-07-26T06:08:07.127+00:00")
    private Timestamp creationDate;

    @ManyToOne
    @JoinColumn(name = "recipeId", referencedColumnName = "recipeId")
    @JsonBackReference
    private Recipes recipes;

    @ManyToOne
    @JoinColumn(name = "userId", referencedColumnName = "userId")
    private Users users;
}


