package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.model.InlineResponse2006IngredientsRecipeIngredients;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2006Ingredients
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2006Ingredients   {
  @JsonProperty("id")
  private Integer id = null;

  @JsonProperty("name")
  private String name = null;

  @JsonProperty("recipeIngredients")
  private InlineResponse2006IngredientsRecipeIngredients recipeIngredients = null;

  public InlineResponse2006Ingredients id(Integer id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   **/
  @Schema(description = "")
  
    public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public InlineResponse2006Ingredients name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   **/
  @Schema(description = "")
  
    public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public InlineResponse2006Ingredients recipeIngredients(InlineResponse2006IngredientsRecipeIngredients recipeIngredients) {
    this.recipeIngredients = recipeIngredients;
    return this;
  }

  /**
   * Get recipeIngredients
   * @return recipeIngredients
   **/
  @Schema(description = "")
  
    @Valid
    public InlineResponse2006IngredientsRecipeIngredients getRecipeIngredients() {
    return recipeIngredients;
  }

  public void setRecipeIngredients(InlineResponse2006IngredientsRecipeIngredients recipeIngredients) {
    this.recipeIngredients = recipeIngredients;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponse2006Ingredients inlineResponse2006Ingredients = (InlineResponse2006Ingredients) o;
    return Objects.equals(this.id, inlineResponse2006Ingredients.id) &&
        Objects.equals(this.name, inlineResponse2006Ingredients.name) &&
        Objects.equals(this.recipeIngredients, inlineResponse2006Ingredients.recipeIngredients);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, recipeIngredients);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2006Ingredients {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    recipeIngredients: ").append(toIndentedString(recipeIngredients)).append("\n");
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
