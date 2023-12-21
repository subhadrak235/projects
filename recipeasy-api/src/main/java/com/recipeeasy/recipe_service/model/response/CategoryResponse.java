package com.recipeeasy.recipe_service.model.response;

import com.recipeeasy.recipe_service.model.Categories;
import lombok.Data;

import java.util.List;

@Data
public class CategoryResponse {
   private List<Categories> categories;
   public CategoryResponse(List<Categories> categories)
   {
      this.categories = categories;
   }
}