package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.model.Tags;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2001
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2001   {
  @JsonProperty("image")
  private String image = null;

  @JsonProperty("name")
  private String name = null;

  @JsonProperty("tags")
  private Tags tags = null;

  @JsonProperty("description")
  private String description = null;

  @JsonProperty("servings")
  private Integer servings = null;

  @JsonProperty("cookingTime")
  private Integer cookingTime = null;

  @JsonProperty("caloriesPerServing")
  private Integer caloriesPerServing = null;

  public InlineResponse2001 image(String image) {
    this.image = image;
    return this;
  }

  /**
   * Get image
   * @return image
   **/
  @Schema(description = "")
  
    public String getImage() {
    return image;
  }

  public void setImage(String image) {
    this.image = image;
  }

  public InlineResponse2001 name(String name) {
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

  public InlineResponse2001 tags(Tags tags) {
    this.tags = tags;
    return this;
  }

  /**
   * Get tags
   * @return tags
   **/
  @Schema(description = "")
  
    @Valid
    public Tags getTags() {
    return tags;
  }

  public void setTags(Tags tags) {
    this.tags = tags;
  }

  public InlineResponse2001 description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   **/
  @Schema(description = "")
  
    public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public InlineResponse2001 servings(Integer servings) {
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

  public InlineResponse2001 cookingTime(Integer cookingTime) {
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

  public InlineResponse2001 caloriesPerServing(Integer caloriesPerServing) {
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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponse2001 inlineResponse2001 = (InlineResponse2001) o;
    return Objects.equals(this.image, inlineResponse2001.image) &&
        Objects.equals(this.name, inlineResponse2001.name) &&
        Objects.equals(this.tags, inlineResponse2001.tags) &&
        Objects.equals(this.description, inlineResponse2001.description) &&
        Objects.equals(this.servings, inlineResponse2001.servings) &&
        Objects.equals(this.cookingTime, inlineResponse2001.cookingTime) &&
        Objects.equals(this.caloriesPerServing, inlineResponse2001.caloriesPerServing);
  }

  @Override
  public int hashCode() {
    return Objects.hash(image, name, tags, description, servings, cookingTime, caloriesPerServing);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2001 {\n");
    
    sb.append("    image: ").append(toIndentedString(image)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    servings: ").append(toIndentedString(servings)).append("\n");
    sb.append("    cookingTime: ").append(toIndentedString(cookingTime)).append("\n");
    sb.append("    caloriesPerServing: ").append(toIndentedString(caloriesPerServing)).append("\n");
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
