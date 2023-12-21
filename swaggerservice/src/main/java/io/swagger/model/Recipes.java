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
 * Recipes
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class Recipes   {
  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("title")
  private String title = null;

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

  public Recipes id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   **/
  @Schema(description = "")
  
    public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Recipes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Get title
   * @return title
   **/
  @Schema(description = "")
  
    public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Recipes preparationSteps(String preparationSteps) {
    this.preparationSteps = preparationSteps;
    return this;
  }

  /**
   * Get preparationSteps
   * @return preparationSteps
   **/
  @Schema(description = "")
  
    public String getPreparationSteps() {
    return preparationSteps;
  }

  public void setPreparationSteps(String preparationSteps) {
    this.preparationSteps = preparationSteps;
  }

  public Recipes cookingTime(Integer cookingTime) {
    this.cookingTime = cookingTime;
    return this;
  }

  /**
   * Get cookingTime
   * @return cookingTime
   **/
  @Schema(description = "")
  
    public Integer getCookingTime() {
    return cookingTime;
  }

  public void setCookingTime(Integer cookingTime) {
    this.cookingTime = cookingTime;
  }

  public Recipes servings(Integer servings) {
    this.servings = servings;
    return this;
  }

  /**
   * Get servings
   * @return servings
   **/
  @Schema(description = "")
  
    public Integer getServings() {
    return servings;
  }

  public void setServings(Integer servings) {
    this.servings = servings;
  }

  public Recipes difficultLevel(String difficultLevel) {
    this.difficultLevel = difficultLevel;
    return this;
  }

  /**
   * Get difficultLevel
   * @return difficultLevel
   **/
  @Schema(description = "")
  
    public String getDifficultLevel() {
    return difficultLevel;
  }

  public void setDifficultLevel(String difficultLevel) {
    this.difficultLevel = difficultLevel;
  }

  public Recipes averageRating(BigDecimal averageRating) {
    this.averageRating = averageRating;
    return this;
  }

  /**
   * Get averageRating
   * @return averageRating
   **/
  @Schema(description = "")
  
    @Valid
    public BigDecimal getAverageRating() {
    return averageRating;
  }

  public void setAverageRating(BigDecimal averageRating) {
    this.averageRating = averageRating;
  }

  public Recipes creationDate(OffsetDateTime creationDate) {
    this.creationDate = creationDate;
    return this;
  }

  /**
   * Get creationDate
   * @return creationDate
   **/
  @Schema(description = "")
  
    @Valid
    public OffsetDateTime getCreationDate() {
    return creationDate;
  }

  public void setCreationDate(OffsetDateTime creationDate) {
    this.creationDate = creationDate;
  }

  public Recipes lastModifiedDate(OffsetDateTime lastModifiedDate) {
    this.lastModifiedDate = lastModifiedDate;
    return this;
  }

  /**
   * Get lastModifiedDate
   * @return lastModifiedDate
   **/
  @Schema(description = "")
  
    @Valid
    public OffsetDateTime getLastModifiedDate() {
    return lastModifiedDate;
  }

  public void setLastModifiedDate(OffsetDateTime lastModifiedDate) {
    this.lastModifiedDate = lastModifiedDate;
  }

  public Recipes caloriesPerServing(Integer caloriesPerServing) {
    this.caloriesPerServing = caloriesPerServing;
    return this;
  }

  /**
   * Get caloriesPerServing
   * @return caloriesPerServing
   **/
  @Schema(description = "")
  
    public Integer getCaloriesPerServing() {
    return caloriesPerServing;
  }

  public void setCaloriesPerServing(Integer caloriesPerServing) {
    this.caloriesPerServing = caloriesPerServing;
  }

  public Recipes dietaryRestriction(String dietaryRestriction) {
    this.dietaryRestriction = dietaryRestriction;
    return this;
  }

  /**
   * Get dietaryRestriction
   * @return dietaryRestriction
   **/
  @Schema(description = "")
  
    public String getDietaryRestriction() {
    return dietaryRestriction;
  }

  public void setDietaryRestriction(String dietaryRestriction) {
    this.dietaryRestriction = dietaryRestriction;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Recipes recipes = (Recipes) o;
    return Objects.equals(this.id, recipes.id) &&
        Objects.equals(this.title, recipes.title) &&
        Objects.equals(this.preparationSteps, recipes.preparationSteps) &&
        Objects.equals(this.cookingTime, recipes.cookingTime) &&
        Objects.equals(this.servings, recipes.servings) &&
        Objects.equals(this.difficultLevel, recipes.difficultLevel) &&
        Objects.equals(this.averageRating, recipes.averageRating) &&
        Objects.equals(this.creationDate, recipes.creationDate) &&
        Objects.equals(this.lastModifiedDate, recipes.lastModifiedDate) &&
        Objects.equals(this.caloriesPerServing, recipes.caloriesPerServing) &&
        Objects.equals(this.dietaryRestriction, recipes.dietaryRestriction);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, preparationSteps, cookingTime, servings, difficultLevel, averageRating, creationDate, lastModifiedDate, caloriesPerServing, dietaryRestriction);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Recipes {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    preparationSteps: ").append(toIndentedString(preparationSteps)).append("\n");
    sb.append("    cookingTime: ").append(toIndentedString(cookingTime)).append("\n");
    sb.append("    servings: ").append(toIndentedString(servings)).append("\n");
    sb.append("    difficultLevel: ").append(toIndentedString(difficultLevel)).append("\n");
    sb.append("    averageRating: ").append(toIndentedString(averageRating)).append("\n");
    sb.append("    creationDate: ").append(toIndentedString(creationDate)).append("\n");
    sb.append("    lastModifiedDate: ").append(toIndentedString(lastModifiedDate)).append("\n");
    sb.append("    caloriesPerServing: ").append(toIndentedString(caloriesPerServing)).append("\n");
    sb.append("    dietaryRestriction: ").append(toIndentedString(dietaryRestriction)).append("\n");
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
