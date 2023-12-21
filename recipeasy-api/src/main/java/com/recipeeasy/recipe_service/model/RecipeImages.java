package com.recipeeasy.recipe_service.model;

import com.recipeeasy.recipe_service.model.embeddable.RecipeImagesId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="recipe_images")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RecipeImages {
    @EmbeddedId
    private RecipeImagesId id;
    @ManyToOne
    @JoinColumn(name = "imageId", referencedColumnName = "imageId", insertable = false, updatable = false)
    private Images images;
}
