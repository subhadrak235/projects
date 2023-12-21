package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2004
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2004   {
  @JsonProperty("images")
  private String images = null;

  @JsonProperty("title")
  private String title = null;

  @JsonProperty("dietaryRestriction")
  private String dietaryRestriction = null;

  @JsonProperty("cookingTime")
  private Integer cookingTime = null;

  @JsonProperty("difficultLevel")
  private String difficultLevel = null;

  public InlineResponse2004 images(String images) {
    this.images = images;
    return this;
  }

  /**
   * Get images
   * @return images
   **/
  @Schema(description = "")
  
    public String getImages() {
    return images;
  }

  public void setImages(String images) {
    this.images = images;
  }

  public InlineResponse2004 title(String title) {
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

  public InlineResponse2004 dietaryRestriction(String dietaryRestriction) {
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

  public InlineResponse2004 cookingTime(Integer cookingTime) {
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

  public InlineResponse2004 difficultLevel(String difficultLevel) {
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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponse2004 inlineResponse2004 = (InlineResponse2004) o;
    return Objects.equals(this.images, inlineResponse2004.images) &&
        Objects.equals(this.title, inlineResponse2004.title) &&
        Objects.equals(this.dietaryRestriction, inlineResponse2004.dietaryRestriction) &&
        Objects.equals(this.cookingTime, inlineResponse2004.cookingTime) &&
        Objects.equals(this.difficultLevel, inlineResponse2004.difficultLevel);
  }

  @Override
  public int hashCode() {
    return Objects.hash(images, title, dietaryRestriction, cookingTime, difficultLevel);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2004 {\n");
    
    sb.append("    images: ").append(toIndentedString(images)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    dietaryRestriction: ").append(toIndentedString(dietaryRestriction)).append("\n");
    sb.append("    cookingTime: ").append(toIndentedString(cookingTime)).append("\n");
    sb.append("    difficultLevel: ").append(toIndentedString(difficultLevel)).append("\n");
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
