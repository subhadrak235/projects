package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponse2002
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class InlineResponse2002   {
  @JsonProperty("images")
  private String images = null;

  @JsonProperty("recipenamesList")
  private String recipenamesList = null;

  public InlineResponse2002 images(String images) {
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

  public InlineResponse2002 recipenamesList(String recipenamesList) {
    this.recipenamesList = recipenamesList;
    return this;
  }

  /**
   * Get recipenamesList
   * @return recipenamesList
   **/
  @Schema(description = "")
  
    public String getRecipenamesList() {
    return recipenamesList;
  }

  public void setRecipenamesList(String recipenamesList) {
    this.recipenamesList = recipenamesList;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponse2002 inlineResponse2002 = (InlineResponse2002) o;
    return Objects.equals(this.images, inlineResponse2002.images) &&
        Objects.equals(this.recipenamesList, inlineResponse2002.recipenamesList);
  }

  @Override
  public int hashCode() {
    return Objects.hash(images, recipenamesList);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2002 {\n");
    
    sb.append("    images: ").append(toIndentedString(images)).append("\n");
    sb.append("    recipenamesList: ").append(toIndentedString(recipenamesList)).append("\n");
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
