package com.recipeeasy.recipe_service.model;

import com.recipeeasy.recipe_service.model.embeddable.RecipeCategoriesId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="recipe_categories")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RecipeCategories {
    @EmbeddedId
    private RecipeCategoriesId id;

    @ManyToOne
    @JoinColumn(name = "categoryId", referencedColumnName = "categoryId", insertable = false, updatable = false)
    private Categories categories;
}
