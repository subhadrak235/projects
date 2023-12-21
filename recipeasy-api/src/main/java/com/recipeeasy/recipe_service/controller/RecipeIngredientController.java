package com.recipeeasy.recipe_service.controller;


import com.recipeeasy.recipe_service.model.Ingredients;
import com.recipeeasy.recipe_service.model.RecipeCategories;
import com.recipeeasy.recipe_service.model.RecipeIngredients;
import com.recipeeasy.recipe_service.repository.IngredientRepository;
import com.recipeeasy.recipe_service.repository.RecipeCategoryRepository;
import com.recipeeasy.recipe_service.repository.RecipeIngredientRepository;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/recipeeasy")
@CrossOrigin("http://localhost:3000")
@Hidden
public class RecipeIngredientController {
     private RecipeIngredientRepository recipeIngredientsRepository;
    private IngredientRepository ingredientRepository;
    private RecipeCategoryRepository recipeCategoryRepository;
    @Autowired
    public  RecipeIngredientController(RecipeIngredientRepository recipeIngredientsRepository, IngredientRepository ingredientRepository,
                                       RecipeCategoryRepository recipeCategoryRepository) {
        this.recipeIngredientsRepository = recipeIngredientsRepository;
        this.ingredientRepository = ingredientRepository;
        this.recipeCategoryRepository = recipeCategoryRepository;
    }
    @GetMapping("/recipesIn")
   public ResponseEntity<List<RecipeIngredients>> displayRecipesIngre()
    {
        return new ResponseEntity<>(recipeIngredientsRepository.findAll(), HttpStatusCode.valueOf(200));
    }
    @GetMapping("/ingredients")
    public ResponseEntity<List<Ingredients>> displayIngredients()
    {
        return new ResponseEntity<>(ingredientRepository.findAll(), HttpStatusCode.valueOf(200));
    }
    @GetMapping("/category")
    public List<RecipeCategories> displayCategories()
    {
        return recipeCategoryRepository.findAll();
    }
    }
