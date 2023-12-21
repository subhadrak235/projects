package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import org.threeten.bp.OffsetDateTime;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * RecipeBody
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class RecipeBody   {
  @JsonProperty("name")
  private String name = null;

  @JsonProperty("description")
  private String description = null;

  @JsonProperty("preparationSteps")
  private String preparationSteps = null;

  @JsonProperty("cookingTime")
  private Integer cookingTime = null;

  @JsonProperty("servings")
  private Integer servings = null;

  @JsonProperty("difficultLevel")
  private String difficultLevel = null;

  @JsonProperty("averageRating")
  private BigDecimal averageRating = null;

  @JsonProperty("creationDate")
  private OffsetDateTime creationDate = null;

  @JsonProperty("lastModifiedDate")
  private OffsetDateTime lastModifiedDate = null;

  @JsonProperty("caloriesPerServing")
  private Integer caloriesPerServing = null;

  @JsonProperty("dietaryRestriction")
  private String dietaryRestriction = null;

  @JsonProperty("image")
  private String image = null;

  public RecipeBody name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Provide title of the recipe
   * @return name
   **/
  @Schema(description = "Provide title of the recipe")
  
    public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public RecipeBody description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Provide description for the Recipe
   * @return description
   **/
  @Schema(description = "Provide description for the Recipe")
  
    public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public RecipeBody preparationSteps(String preparationSteps) {
    this.preparationSteps = preparationSteps;
    return this;
  }

  /**
   * Provide process to prepare the Recipe
   * @return preparationSteps
   **/
  @Schema(description = "Provide process to prepare the Recipe")
  
    public String getPreparationSteps() {
    return preparationSteps;
  }

  public void setPreparationSteps(String preparationSteps) {
    this.preparationSteps = preparationSteps;
  }

  public RecipeBody cookingTime(Integer cookingTime) {
    this.cookingTime = cookingTime;
    return this;
  }

  /**
   * Provide time required to cook the recipe
   * @return cookingTime
   **/
  @Schema(description = "Provide time required to cook the recipe")
  
    public Integer getCookingTime() {
    return cookingTime;
  }

  public void setCookingTime(Integer cookingTime) {
    this.cookingTime = cookingTime;
  }

  public RecipeBody servings(Integer servings) {
    this.servings = servings;
    return this;
  }

  /**
   * Input for how many servings recipe can be made with given details
   * @return servings
   **/
  @Schema(description = "Input for how many servings recipe can be made with given details")
  
    public Integer getServings() {
    return servings;
  }

  public void setServings(Integer servings) {
    this.servings = servings;
  }

  public RecipeBody difficultLevel(String difficultLevel) {
    this.difficultLevel = difficultLevel;
    return this;
  }

  /**
   * Provide difficultness of the Recipe
   * @return difficultLevel
   **/
  @Schema(description = "Provide difficultness of the Recipe")
  
    public String getDifficultLevel() {
    return difficultLevel;
  }

  public void setDifficultLevel(String difficultLevel) {
    this.difficultLevel = difficultLevel;
  }

  public RecipeBody averageRating(BigDecimal averageRating) {
    this.averageRating = averageRating;
    return this;
  }

  /**
   * Provide rating for the Recipe
   * @return averageRating
   **/
  @Schema(description = "Provide rating for the Recipe")
  
    @Valid
    public BigDecimal getAverageRating() {
    return averageRating;
  }

  public void setAverageRating(BigDecimal averageRating) {
    this.averageRating = averageRating;
  }

  public RecipeBody creationDate(OffsetDateTime creationDate) {
    this.creationDate = creationDate;
    return this;
  }

  /**
   * Takes time at which recipe is created
   * @return creationDate
   **/
  @Schema(description = "Takes time at which recipe is created")
  
    @Valid
    public OffsetDateTime getCreationDate() {
    return creationDate;
  }

  public void setCreationDate(OffsetDateTime creationDate) {
    this.creationDate = creationDate;
  }

  public RecipeBody lastModifiedDate(OffsetDateTime lastModifiedDate) {
    this.lastModifiedDate = lastModifiedDate;
    return this;
  }

  /**
   * Takes time at which recipe is updated
   * @return lastModifiedDate
   **/
  @Schema(description = "Takes time at which recipe is updated")
  
    @Valid
    public OffsetDateTime getLastModifiedDate() {
    return lastModifiedDate;
  }

  public void setLastModifiedDate(OffsetDateTime lastModifiedDate) {
    this.lastModifiedDate = lastModifiedDate;
  }

  public RecipeBody caloriesPerServing(Integer caloriesPerServing) {
    this.caloriesPerServing = caloriesPerServing;
    return this;
  }

  /**
   * Input for how many calories will come for one serving of recipe
   * @return caloriesPerServing
   **/
  @Schema(description = "Input for how many calories will come for one serving of recipe")
  
    public Integer getCaloriesPerServing() {
    return caloriesPerServing;
  }

  public void setCaloriesPerServing(Integer caloriesPerServing) {
    this.caloriesPerServing = caloriesPerServing;
  }

  public RecipeBody dietaryRestriction(String dietaryRestriction) {
    this.dietaryRestriction = dietaryRestriction;
    return this;
  }

  /**
   * Provide dietaryRestriction of the Recipe
   * @return dietaryRestriction
   **/
  @Schema(description = "Provide dietaryRestriction of the Recipe")
  
    public String getDietaryRestriction() {
    return dietaryRestriction;
  }

  public void setDietaryRestriction(String dietaryRestriction) {
    this.dietaryRestriction = dietaryRestriction;
  }

  public RecipeBody image(String image) {
    this.image = image;
    return this;
  }

  /**
   * Provide images related to the Recipe
   * @return image
   **/
  @Schema(description = "Provide images related to the Recipe")
  
    public String getImage() {
    return image;
  }

  public void setImage(String image) {
    this.image = image;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecipeBody recipeBody = (RecipeBody) o;
    return Objects.equals(this.name, recipeBody.name) &&
        Objects.equals(this.description, recipeBody.description) &&
        Objects.equals(this.preparationSteps, recipeBody.preparationSteps) &&
        Objects.equals(this.cookingTime, recipeBody.cookingTime) &&
        Objects.equals(this.servings, recipeBody.servings) &&
        Objects.equals(this.difficultLevel, recipeBody.difficultLevel) &&
        Objects.equals(this.averageRating, recipeBody.averageRating) &&
        Objects.equals(this.creationDate, recipeBody.creationDate) &&
        Objects.equals(this.lastModifiedDate, recipeBody.lastModifiedDate) &&
        Objects.equals(this.caloriesPerServing, recipeBody.caloriesPerServing) &&
        Objects.equals(this.dietaryRestriction, recipeBody.dietaryRestriction) &&
        Objects.equals(this.image, recipeBody.image);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, description, preparationSteps, cookingTime, servings, difficultLevel, averageRating, creationDate, lastModifiedDate, caloriesPerServing, dietaryRestriction, image);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecipeBody {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    preparationSteps: ").append(toIndentedString(preparationSteps)).append("\n");
    sb.append("    cookingTime: ").append(toIndentedString(cookingTime)).append("\n");
    sb.append("    servings: ").append(toIndentedString(servings)).append("\n");
    sb.append("    difficultLevel: ").append(toIndentedString(difficultLevel)).append("\n");
    sb.append("    averageRating: ").append(toIndentedString(averageRating)).append("\n");
    sb.append("    creationDate: ").append(toIndentedString(creationDate)).append("\n");
    sb.append("    lastModifiedDate: ").append(toIndentedString(lastModifiedDate)).append("\n");
    sb.append("    caloriesPerServing: ").append(toIndentedString(caloriesPerServing)).append("\n");
    sb.append("    dietaryRestriction: ").append(toIndentedString(dietaryRestriction)).append("\n");
    sb.append("    image: ").append(toIndentedString(image)).append("\n");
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
