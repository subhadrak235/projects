package com.recipeeasy.recipe_service.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="favourites")
@IdClass(Favourites.class)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Favourites {
    @Id
    @ManyToOne
    @JoinColumn(name="recipeId", referencedColumnName = "recipeId")
    private Recipes recipes;
//    @Id
//    @ManyToOne
//    @JoinColumn(name="userId", referencedColumnName = "userId")
//    private Users users;
}
