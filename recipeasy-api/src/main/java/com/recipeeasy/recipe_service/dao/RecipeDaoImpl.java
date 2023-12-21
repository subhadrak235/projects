package com.recipeeasy.recipe_service.dao;

import com.recipeeasy.recipe_service.dto.*;
import com.recipeeasy.recipe_service.model.Recipes;
import com.recipeeasy.recipe_service.repository.RecipeRepository;
import com.recipeeasy.recipe_service.repository.ReviewRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RecipeDaoImpl implements RecipeDao{
    private RecipeRepository recipeRepository;
    private ReviewRepository reviewRepository;
    @PersistenceContext
    private EntityManager entityManager;
    @Autowired
    public RecipeDaoImpl (RecipeRepository recipeRepository, ReviewRepository reviewRepository)
    {
        this.recipeRepository = recipeRepository;
        this.reviewRepository = reviewRepository;
    }
    @Override
    public Recipes getRecipeById(int recipeId) {
        return  recipeRepository.findById(recipeId).orElse(null);
    }
    @Override
    public List<Recipes> getAllRecipes()
    {
        return recipeRepository.findAll();
    }

    @Override
    public List<RecipeBox> getRecipeBox() {
        return recipeRepository.findRecipeBox();
    }
    @Override
    public List<RecipeBox> getExploreMore() {
        return recipeRepository.findExploreMore();
    }
    @Override
    public List<RecipeBox> getHoliday() {
        return recipeRepository.findHolidayRecipe();
    }
    @Override
    public Optional<Healthy> getHealthy() {
            TypedQuery<Healthy> query = entityManager.createQuery(
                    "select new com.recipeeasy.recipe_service.dto.Healthy(r.recipeId, r.recipeTitle, i.imageUrl,r.cookingTime,r.description, r.servings, r.caloriesPerServing ,u.firstName, r.creationDate) from Recipes r inner join RecipeImages ri on r.recipeId=ri.id.recipeId inner join Images i on i.imageId=ri.id.imageId inner join users u on u.userId = r.users.userId where r.caloriesPerServing =(select min(caloriesPerServing) from Recipes) ", Healthy.class);
            query.setMaxResults(1);
            List<Healthy> results = query.getResultList();
            return results.isEmpty() ? null : Optional.ofNullable(results.get(0));
        }
    @Override
    public List<Trending> getTrending() {
        return recipeRepository.findTrending();
    }
    @Override
    public Optional<RecipeDay> getRecipeDay(int categoryId) {
            TypedQuery<RecipeDay> query = entityManager.createQuery(
                    "select new com.recipeeasy.recipe_service.dto.RecipeDay  (r.recipeId, r.recipeTitle, i.imageUrl,r.description,r.dietaryRestriction,re.rating) from Recipes r inner join RecipeImages ri on r.recipeId=ri.id.recipeId inner join Images i on i.imageId=ri.id.imageId inner join Reviews re on r.recipeId = re.recipes.recipeId inner join RecipeCategories rc on rc.id.recipeId=r.recipeId inner join Categories c on c.categoryId=rc.id.categoryId where c.categoryId = :categoryId order by r.recipeId desc", RecipeDay.class);
            query.setParameter("categoryId", categoryId);
            query.setMaxResults(1);
            List<RecipeDay> results = query.getResultList();
            return results.isEmpty() ? null : Optional.ofNullable(results.get(0));
        }

    @Override
    public List<ExploreRecipes> getExploreRecipes(int categoryId) {
        return recipeRepository.findExploreRecipes(categoryId);
    }


    @Override
    public void saveRecipe(Recipes recipe) {
            recipeRepository.save(recipe);
    }
    @Override
    public Boolean existsByRecipeTitle(String recipeTitle)
    {
        return recipeRepository.existsByRecipeTitle(recipeTitle);
    }
}
