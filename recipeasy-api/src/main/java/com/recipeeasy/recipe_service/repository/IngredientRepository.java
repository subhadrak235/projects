package com.recipeeasy.recipe_service.repository;


import com.recipeeasy.recipe_service.model.Ingredients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredients,Integer> {
}
