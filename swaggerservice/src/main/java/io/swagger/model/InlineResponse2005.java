package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.model.Review;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2005
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2005   {
  @JsonProperty("images")
  private String images = null;

  @JsonProperty("title")
  private String title = null;

  @JsonProperty("description")
  private String description = null;

  @JsonProperty("dietaryRestriction")
  private String dietaryRestriction = null;

  @JsonProperty("reviews")
  private Review reviews = null;

  public InlineResponse2005 images(String images) {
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

  public InlineResponse2005 title(String title) {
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

  public InlineResponse2005 description(String description) {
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

  public InlineResponse2005 dietaryRestriction(String dietaryRestriction) {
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

  public InlineResponse2005 reviews(Review reviews) {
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
    InlineResponse2005 inlineResponse2005 = (InlineResponse2005) o;
    return Objects.equals(this.images, inlineResponse2005.images) &&
        Objects.equals(this.title, inlineResponse2005.title) &&
        Objects.equals(this.description, inlineResponse2005.description) &&
        Objects.equals(this.dietaryRestriction, inlineResponse2005.dietaryRestriction) &&
        Objects.equals(this.reviews, inlineResponse2005.reviews);
  }

  @Override
  public int hashCode() {
    return Objects.hash(images, title, description, dietaryRestriction, reviews);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2005 {\n");
    
    sb.append("    images: ").append(toIndentedString(images)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    dietaryRestriction: ").append(toIndentedString(dietaryRestriction)).append("\n");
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
