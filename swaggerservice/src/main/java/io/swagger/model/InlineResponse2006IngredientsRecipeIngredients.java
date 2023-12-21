package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2006IngredientsRecipeIngredients
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2006IngredientsRecipeIngredients   {
  @JsonProperty("quantity")
  private String quantity = null;

  @JsonProperty("unitofmeasurement")
  private String unitofmeasurement = null;

  public InlineResponse2006IngredientsRecipeIngredients quantity(String quantity) {
    this.quantity = quantity;
    return this;
  }

  /**
   * Get quantity
   * @return quantity
   **/
  @Schema(description = "")
  
    public String getQuantity() {
    return quantity;
  }

  public void setQuantity(String quantity) {
    this.quantity = quantity;
  }

  public InlineResponse2006IngredientsRecipeIngredients unitofmeasurement(String unitofmeasurement) {
    this.unitofmeasurement = unitofmeasurement;
    return this;
  }

  /**
   * Get unitofmeasurement
   * @return unitofmeasurement
   **/
  @Schema(description = "")
  
    public String getUnitofmeasurement() {
    return unitofmeasurement;
  }

  public void setUnitofmeasurement(String unitofmeasurement) {
    this.unitofmeasurement = unitofmeasurement;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponse2006IngredientsRecipeIngredients inlineResponse2006IngredientsRecipeIngredients = (InlineResponse2006IngredientsRecipeIngredients) o;
    return Objects.equals(this.quantity, inlineResponse2006IngredientsRecipeIngredients.quantity) &&
        Objects.equals(this.unitofmeasurement, inlineResponse2006IngredientsRecipeIngredients.unitofmeasurement);
  }

  @Override
  public int hashCode() {
    return Objects.hash(quantity, unitofmeasurement);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2006IngredientsRecipeIngredients {\n");
    
    sb.append("    quantity: ").append(toIndentedString(quantity)).append("\n");
    sb.append("    unitofmeasurement: ").append(toIndentedString(unitofmeasurement)).append("\n");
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
