package MethodSignatures;

import jdk.jfr.Category;

import java.util.List;
import java.util.Optional;

public class Signatures {
    //Repository Class
    private ServiceClass serviceclass;
    private RepositoryClass repository;

    //SignUp
    public String addUserData() {
        //save() -> Saves the user details
    }

    //Login
    public String login() {
        //Matches() -> To check with details present in DB
    }

    // Trending Recipe
    public Optional<Recipe> trending_Recipe() {
        // Use get_random_recipe() -> from Service Class
    }

    //Helathy Recipe
    public Optional<Recipe> healthy_Recipe() {
        //Use get_healthy_recipe() -> from Service Class
    }

    //Categories
    public List<String> displayCategories() {
        //get category_name() -> To fetch all names of the Categories
    }

   //Recipe Box,Explore More and Seasonal Recipes
    public List<String> displayRecipeBox()
    {
        //get recipe_name() -> Fetches names of the recipies
    }
    //Recipe of the Day!
    public List<String> recipe_of_the_day()
    {
        //Get Recipe Name, Recipe desc,Dietary Info from Recipe Table
    }
    //Explore Recipes, Top Results, Strories, Latest, Popular
    public List<String> explore_recipes()
    {
        // Cooking Time, Name , Info related to the recipe
    }
    //Add New Recipe
    public String add_new_recipe()
    {
        //save() -> To save information of recipe
        // Then return a message when details get saved succesfully
    }
    //About Recipe
    public List<String> recipe_details()
    {
        //Contains information related to Ingredients, Process, Rating, Likes of the Recipe
    }
//Service Class:
    private List<User> userDetails;
    private List<Recipe> recipeDetails;
    private RepositoryClass repository;
    public Optional<Recipe> get_random_recipe()
    {
        //Need to  return recipe based on highest likes and comments
    }
    public Optional<Recipe> get_healthy_recipe()
    {
        //Display a healthy recipe based on fewer calories count
    }

}



