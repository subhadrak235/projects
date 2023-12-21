package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2003
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2003   {
  @JsonProperty("images")
  private String images = null;

  @JsonProperty("seasonalrecipenamesList")
  private String seasonalrecipenamesList = null;

  public InlineResponse2003 images(String images) {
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

  public InlineResponse2003 seasonalrecipenamesList(String seasonalrecipenamesList) {
    this.seasonalrecipenamesList = seasonalrecipenamesList;
    return this;
  }

  /**
   * Get seasonalrecipenamesList
   * @return seasonalrecipenamesList
   **/
  @Schema(description = "")
  
    public String getSeasonalrecipenamesList() {
    return seasonalrecipenamesList;
  }

  public void setSeasonalrecipenamesList(String seasonalrecipenamesList) {
    this.seasonalrecipenamesList = seasonalrecipenamesList;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponse2003 inlineResponse2003 = (InlineResponse2003) o;
    return Objects.equals(this.images, inlineResponse2003.images) &&
        Objects.equals(this.seasonalrecipenamesList, inlineResponse2003.seasonalrecipenamesList);
  }

  @Override
  public int hashCode() {
    return Objects.hash(images, seasonalrecipenamesList);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2003 {\n");
    
    sb.append("    images: ").append(toIndentedString(images)).append("\n");
    sb.append("    seasonalrecipenamesList: ").append(toIndentedString(seasonalrecipenamesList)).append("\n");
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
