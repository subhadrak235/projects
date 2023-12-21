package com.recipeeasy.recipe_service.model;

import com.recipeeasy.recipe_service.model.embeddable.RecipeTagsId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="recipe_tags")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RecipeTags {
    @EmbeddedId
    private RecipeTagsId id;

    @ManyToOne
    @JoinColumn(name = "tagId", referencedColumnName = "tagId", insertable = false, updatable = false)
    private Tags tags;
}
