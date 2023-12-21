package com.recipeeasy.recipe_service.controller;

import com.recipeeasy.recipe_service.dao.RecipeDaoImpl;
import com.recipeeasy.recipe_service.dto.*;
import com.recipeeasy.recipe_service.model.Recipes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("http://localhost:5938")
@RequestMapping("/api/recipeasy")
@Tag(name = "Recipe Controller")
public class RecipeController {
    private RecipeDaoImpl recipeDaoImpl;
    @Autowired
    public RecipeController(RecipeDaoImpl recipeDaoImpl)
    {
        this.recipeDaoImpl = recipeDaoImpl;
    }
    @Operation(
            summary = "Fetch all Recipes",
            description = "This endpoint is used to fetch data related to Recipes"
    )
    @ApiResponse(responseCode = "200", description= "OK - Successfully retrieved required data")
    @GetMapping("/recipes")
    public List<Recipes> getRecipes()
    {
        return recipeDaoImpl.getAllRecipes();
    }
    @Operation(
            summary = "Fetch one particular Recipe",
            description = "This endpoint is used to fetch data related to any particular Recipes"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description= "OK - Successfully retrieved required data"),
            @ApiResponse(responseCode = "404", description = "Not Found - Recipe with the given ID does not exist"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error - An error occurred while processing the request"),
            @ApiResponse(responseCode= "400", description=  "Invalid Recipe Id")
    })
    @GetMapping("/recipes/{recipeId}")
    public ResponseEntity<? extends Object> getRecipeById(@PathVariable String recipeId)
    {
        try
        {
         int id = Integer.parseInt(recipeId);
         Recipes recipes = recipeDaoImpl.getRecipeById(id);
         if(recipes==null)
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recipe not found");
         else
             return ResponseEntity.ok(recipes);
        }
        catch (NumberFormatException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid ID format");
        }
        catch (Exception e) {
                e.printStackTrace();
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error: An unexpected error occurred.");
        }
    }
    @Operation(
            summary = "Fetch Recipebox data",
            description = "This endpoint is used to fetch data related to Recipe box"
    )
    @ApiResponse(responseCode = "200", description = "OK - Successfully retrieved required data")
    @GetMapping("/recipebox")
    public List<RecipeBox> displayRecipeboxNames()
    {
        return recipeDaoImpl.getRecipeBox();
    }
    @Operation(
            summary = "Fetch Exploremore data",
            description = "This endpoint is used to fetch data related to Exploremore"
    )
    @ApiResponse(responseCode= "200", description = "OK - Successfully retrieved required data")
    @GetMapping("/exploremore")
    public List<RecipeBox> displayExploreMore()
    {
        return recipeDaoImpl.getExploreMore();
    }
    @Operation(
            summary = "Fetch Holiday data",
            description = "This endpoint is used to fetch data related to Holiday"
    )
    @ApiResponse(responseCode= "200", description = "OK - Successfully retrieved required data")
    @GetMapping("/holiday")
    public List<RecipeBox> displayHoliday()
    {
        return recipeDaoImpl.getHoliday();
    }
    @Operation(
            summary = "Fetch Healthy recipe data",
            description = "This endpoint is used to fetch data related to Healthy recipe"
    )
    @ApiResponse(responseCode= "200", description = "OK - Successfully retrieved required data")
    @GetMapping("/healthy")
    public Optional<Healthy> displayHealthy()
    {
        return recipeDaoImpl.getHealthy();
    }
    @Operation(
            summary = "Fetch Trending recipe data",
            description = "This endpoint is used to fetch data related to Trending recipe"
    )
    @ApiResponse(responseCode= "200", description = "OK - Successfully retrieved required data")
    @GetMapping("/trending")
    public List<Trending> displayTrending()
    {
        return recipeDaoImpl.getTrending();
    }
    @Operation(
            summary = "Fetch data of Recipe of the day",
            description = "This endpoint is used to fetch data of Recipe of the day based on particular category"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode= "200", description = "OK - Successfully retrieved required data"),
            @ApiResponse(responseCode = "404", description = "Not Found - Recipe with the given Category ID does not exist"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error - An error occurred while processing the request"),
            @ApiResponse(responseCode = "400", description = "Invalid Category Id")
    })
    @GetMapping("/recipeoftheday/{categoryId}")
    public ResponseEntity<? extends Object> displayRecipeDay(@PathVariable String categoryId)
    {
            try
            {
                int id = Integer.parseInt(categoryId);
                Optional<RecipeDay> recipeDay = recipeDaoImpl.getRecipeDay(id);
                if(recipeDay == null)
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recipe not found with given Category Id");
                else
                    return ResponseEntity.ok(recipeDay);
            }
            catch (NumberFormatException e) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid ID format");
            }
            catch (Exception e) {
                e.printStackTrace();
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error: An unexpected error occurred.");
            }
        }
    @Operation(
            summary = "Fetch data of Explore Recipes",
            description = "This endpoint is used to fetch data of Explore Recipes based on particular category"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode= "200", description = "OK - Successfully retrieved required data"),
            @ApiResponse(responseCode = "404",description = "Not Found - Recipes with the Category ID does not exist"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error - An error occurred while processing the request"),
            @ApiResponse(responseCode = "400", description=  "Invalid Category Id")
    })
    @GetMapping("/explorerecipes/{categoryId}")
    public ResponseEntity<? extends Object> displayExploreRecipes(@PathVariable String  categoryId)
    {
        try
        {
            int id = Integer.parseInt(categoryId);
            List<ExploreRecipes> exploreRecipes = recipeDaoImpl.getExploreRecipes(id);
            if(exploreRecipes.isEmpty())
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Recipes found with given Category Id");
            else
                return ResponseEntity.ok(exploreRecipes);
        }
        catch (NumberFormatException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid ID format");
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error: An unexpected error occurred.");
        }
    }
    @ApiResponse(responseCode = "201", description = "Created - Data saved successfully")
    @PostMapping("/recipes")
    public ResponseEntity<? extends Object> saveRecipe(@RequestBody Recipes recipes)
    {
        String recipeTitle = recipes.getRecipeTitle();
        if(recipeDaoImpl.existsByRecipeTitle(recipeTitle))
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Recipe with this Title already exists");
        else {
            recipeDaoImpl.saveRecipe(recipes);
            return ResponseEntity.status(HttpStatus.CREATED).body("Recipe details are saved successfully with recipe Id: "+recipes.getRecipeId());
        }
    }
}