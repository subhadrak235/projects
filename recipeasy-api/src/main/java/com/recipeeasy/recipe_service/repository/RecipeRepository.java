package com.recipeeasy.recipe_service.repository;


import com.recipeeasy.recipe_service.dto.ExploreRecipes;
import com.recipeeasy.recipe_service.dto.RecipeBox;
import com.recipeeasy.recipe_service.dto.Trending;
import com.recipeeasy.recipe_service.model.Recipes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface RecipeRepository extends JpaRepository<Recipes,Integer> {
    boolean existsByRecipeTitle(String recipeTitle);

    @Query("select new com.recipeeasy.recipe_service.dto.RecipeBox(r.recipeId, r.recipeTitle, i.imageUrl) from Recipes r inner join RecipeImages ri on r.recipeId=ri.id.recipeId inner join Images i on i.imageId=ri.id.imageId")
    List<RecipeBox> findRecipeBox();

    @Query("select new com.recipeeasy.recipe_service.dto.RecipeBox(r.recipeId, r.recipeTitle, i.imageUrl) from Recipes r inner join RecipeImages ri on r.recipeId=ri.id.recipeId inner join Images i on i.imageId=ri.id.imageId where r.averageRating>4")
    List<RecipeBox> findExploreMore();

    @Query("select new com.recipeeasy.recipe_service.dto.RecipeBox(r.recipeId, r.recipeTitle, i.imageUrl) from Recipes r inner join RecipeImages ri on r.recipeId=ri.id.recipeId inner join Images i on i.imageId=ri.id.imageId inner join RecipeCategories rc on rc.id.recipeId= r.recipeId inner join Categories c on c.categoryId=rc.id.categoryId where c.categoryId=13")
    List<RecipeBox> findHolidayRecipe();


    @Query("select new com.recipeeasy.recipe_service.dto.Trending(r.recipeId, r.recipeTitle, i.imageUrl,r.cookingTime,r.description, r.servings, r.caloriesPerServing,c.categoryName,r.cuisine,t.tagName) from Recipes r inner join RecipeImages ri on r.recipeId=ri.id.recipeId inner join Images i on i.imageId=ri.id.imageId inner join RecipeCategories rc on rc.id.recipeId=r.recipeId inner join Categories c on c.categoryId=rc.id.categoryId inner join RecipeTags rt on rt.id.recipeId=r.recipeId inner join Tags t on t.tagId=rt.id.tagId where r.recipeId between 50 and 60")
    List<Trending> findTrending();


    @Query("select new com.recipeeasy.recipe_service.dto.ExploreRecipes(r.recipeId, r.recipeTitle, i.imageUrl, r.difficultyLevel,r.cookingTime,r.dietaryRestriction) from Recipes r inner join RecipeImages ri on r.recipeId=ri.id.recipeId inner join Images i on i.imageId=ri.id.imageId inner join RecipeCategories rc on rc.id.recipeId=r.recipeId inner join Categories c on c.categoryId=rc.id.categoryId where c.categoryId = :categoryId")
    List<ExploreRecipes> findExploreRecipes(int categoryId);


}
