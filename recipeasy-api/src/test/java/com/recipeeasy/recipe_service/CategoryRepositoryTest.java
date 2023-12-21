package com.recipeeasy.recipe_service;

import com.recipeeasy.recipe_service.model.Categories;
import com.recipeeasy.recipe_service.model.Ingredients;
import com.recipeeasy.recipe_service.model.Recipes;
import com.recipeeasy.recipe_service.repository.CategoryRepository;
import com.recipeeasy.recipe_service.repository.IngredientRepository;
import com.recipeeasy.recipe_service.repository.RecipeRepository;
import com.recipeeasy.user_service.model.Users;
import com.recipeeasy.user_service.repository.UsersRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class CategoryRepositoryTest {

	@Autowired

	private CategoryRepository categoryRepository;
	@Autowired
	private RecipeRepository recipeRepository;
	@Autowired
	private IngredientRepository ingredientRepository;
	@Autowired
	private UsersRepository usersRepository;
	@Test
	public void testSaveCategory() {
		Categories categories = new Categories();
		categories.setCategoryName("Seasonal Recipes");
		categoryRepository.save(categories);
		assertNotNull(categories.getCategoryId());
	}

	@Test
	public void testFindByRecipeCategory() {
		List<Categories> categories = categoryRepository.findAll();
		assertEquals("Salad recipes",categories.get(4).getCategoryName());
	}
	@Test
	public void testSaveIngredient() {
		Ingredients ingredients = new Ingredients();
		ingredients.setIngredientName("Oil");
		ingredientRepository.save(ingredients);
		assertNotNull(ingredients.getIngredientId());
	}

	@Test
	public void testFindByIngredient() {
		List<Ingredients> ingredients = ingredientRepository.findAll();
		assertEquals("Salt",ingredients.get(0).getIngredientName());
	}
	@Test
	public void testSaveRecipe() {
		Recipes recipes = new Recipes();
		recipes.setRecipeId(205);
		recipes.setRecipeTitle("Cake");
		Optional<Users> optionalUsers = usersRepository.findById(1);
		Users users = optionalUsers.orElse(new Users());
		recipes.setUsers(users);
		recipes.setCreationDate(new Timestamp(System.currentTimeMillis()));
		recipes.setLastModifiedDate(new Timestamp(System.currentTimeMillis()));
		recipeRepository.save(recipes);
		assertNotNull(recipes.getRecipeId());
	}

	@Test
	public void testFindByRecipe() {
		List<Recipes> recipes = recipeRepository.findAll();
		assertEquals("Thekera Tenga Recipe",recipes.get(4).getRecipeTitle());
	}
	@Test
	public void testDeleteByRecipe() {
		recipeRepository.deleteById(205);
		assertFalse(recipeRepository.existsById(205));
	}

}
