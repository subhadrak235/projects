package com.recipeeasy.recipe_service.controller;

import com.recipeeasy.recipe_service.dao.CategoryDaoImpl;
import com.recipeeasy.recipe_service.model.Categories;
import com.recipeeasy.recipe_service.model.response.CategoryResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@CrossOrigin("http://localhost:3000")
@RequestMapping("/api/recipeasy")
@Tag(name = "Category Controller")
public class CategoryController {
        private final CategoryDaoImpl categoryDaoImpl;
        @Autowired
        public CategoryController(CategoryDaoImpl categoryDaoImpl) {
            this.categoryDaoImpl = categoryDaoImpl;
        }
        @Operation(
                summary = "Fetch all Categories",
                description = "This endpoint is used to fetch data related to Categories"
        )
        @ApiResponse(responseCode = "200", description = "OK - Successfully retrieved required data")

        @GetMapping("/categories")
        public ResponseEntity<CategoryResponse> displayCategoryNames() {
            List<Categories> categories = categoryDaoImpl.getAllCategories();
            return new ResponseEntity<>(new CategoryResponse(categories), HttpStatusCode.valueOf(200));
        }
}
