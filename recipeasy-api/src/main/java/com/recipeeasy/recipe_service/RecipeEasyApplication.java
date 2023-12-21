package com.recipeeasy.recipe_service;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.recipeeasy.user_service", "com.recipeeasy.recipe_service"})
@OpenAPIDefinition(
		info = @Info(
				title = "Recipeasy REST API Documentation",
				description = "Recipeasy REST API Documentation",
				version = "v1.0",
				contact = @Contact(
						name = "Recipeasy",
						email = "recipeasy@gmail.com",
						url = "https://www.recipeasy.com"
				)
		)
)
public class RecipeEasyApplication {

	public static void main(String[] args) {
		SpringApplication.run(RecipeEasyApplication.class, args);
	}

}
