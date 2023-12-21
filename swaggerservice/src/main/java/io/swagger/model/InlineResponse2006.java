package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.model.Images;
import io.swagger.model.InlineResponse2006Ingredients;
import io.swagger.model.Recipes;
import io.swagger.model.Review;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2006
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2006   {
  @JsonProperty("images")
  private Images images = null;

  @JsonProperty("recipeDetails")
  private Recipes recipeDetails = null;

  @JsonProperty("ingredients")
  private InlineResponse2006Ingredients ingredients = null;

  @JsonProperty("reviews")
  private Review reviews = null;

  public InlineResponse2006 images(Images images) {
    this.images = images;
    return this;
  }

  /**
   * Get images
   * @return images
   **/
  @Schema(description = "")
  
    @Valid
    public Images getImages() {
    return images;
  }

  public void setImages(Images images) {
    this.images = images;
  }

  public InlineResponse2006 recipeDetails(Recipes recipeDetails) {
    this.recipeDetails = recipeDetails;
    return this;
  }

  /**
   * Get recipeDetails
   * @return recipeDetails
   **/
  @Schema(description = "")
  
    @Valid
    public Recipes getRecipeDetails() {
    return recipeDetails;
  }

  public void setRecipeDetails(Recipes recipeDetails) {
    this.recipeDetails = recipeDetails;
  }

  public InlineResponse2006 ingredients(InlineResponse2006Ingredients ingredients) {
    this.ingredients = ingredients;
    return this;
  }

  /**
   * Get ingredients
   * @return ingredients
   **/
  @Schema(description = "")
  
    @Valid
    public InlineResponse2006Ingredients getIngredients() {
    return ingredients;
  }

  public void setIngredients(InlineResponse2006Ingredients ingredients) {
    this.ingredients = ingredients;
  }

  public InlineResponse2006 reviews(Review reviews) {
    this.reviews = reviews;
    return this;
  }

  /**
   * Get reviews
   * @return reviews
   **/
  @Schema(description = "")
  
    @Valid
    public Review getReviews() {
    return reviews;
  }

  public void setReviews(Review reviews) {
    this.reviews = reviews;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponse2006 inlineResponse2006 = (InlineResponse2006) o;
    return Objects.equals(this.images, inlineResponse2006.images) &&
        Objects.equals(this.recipeDetails, inlineResponse2006.recipeDetails) &&
        Objects.equals(this.ingredients, inlineResponse2006.ingredients) &&
        Objects.equals(this.reviews, inlineResponse2006.reviews);
  }

  @Override
  public int hashCode() {
    return Objects.hash(images, recipeDetails, ingredients, reviews);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2006 {\n");
    
    sb.append("    images: ").append(toIndentedString(images)).append("\n");
    sb.append("    recipeDetails: ").append(toIndentedString(recipeDetails)).append("\n");
    sb.append("    ingredients: ").append(toIndentedString(ingredients)).append("\n");
    sb.append("    reviews: ").append(toIndentedString(reviews)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
