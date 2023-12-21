package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import org.threeten.bp.OffsetDateTime;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * UserdataBody
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-07-09T11:40:53.800841216Z[GMT]")


public class UserdataBody   {
  @JsonProperty("firstname")
  private String firstname = null;

  @JsonProperty("lastname")
  private String lastname = null;

  @JsonProperty("gender")
  private String gender = null;

  @JsonProperty("phonenumber")
  private Integer phonenumber = null;

  @JsonProperty("speciality")
  private Integer speciality = null;

  @JsonProperty("location")
  private String location = null;

  @JsonProperty("RegistrationDate")
  private OffsetDateTime registrationDate = null;

  public UserdataBody firstname(String firstname) {
    this.firstname = firstname;
    return this;
  }

  /**
   * Please provide your firstname
   * @return firstname
   **/
  @Schema(description = "Please provide your firstname")
  
    public String getFirstname() {
    return firstname;
  }

  public void setFirstname(String firstname) {
    this.firstname = firstname;
  }

  public UserdataBody lastname(String lastname) {
    this.lastname = lastname;
    return this;
  }

  /**
   * Please provide your lastname
   * @return lastname
   **/
  @Schema(description = "Please provide your lastname")
  
    public String getLastname() {
    return lastname;
  }

  public void setLastname(String lastname) {
    this.lastname = lastname;
  }

  public UserdataBody gender(String gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Please provide your gender
   * @return gender
   **/
  @Schema(description = "Please provide your gender")
  
    public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public UserdataBody phonenumber(Integer phonenumber) {
    this.phonenumber = phonenumber;
    return this;
  }

  /**
   * Please provide provide your Phonenumber
   * @return phonenumber
   **/
  @Schema(description = "Please provide provide your Phonenumber")
  
    public Integer getPhonenumber() {
    return phonenumber;
  }

  public void setPhonenumber(Integer phonenumber) {
    this.phonenumber = phonenumber;
  }

  public UserdataBody speciality(Integer speciality) {
    this.speciality = speciality;
    return this;
  }

  /**
   * Please provide your Speciality
   * @return speciality
   **/
  @Schema(description = "Please provide your Speciality")
  
    public Integer getSpeciality() {
    return speciality;
  }

  public void setSpeciality(Integer speciality) {
    this.speciality = speciality;
  }

  public UserdataBody location(String location) {
    this.location = location;
    return this;
  }

  /**
   * Please provide your Location
   * @return location
   **/
  @Schema(description = "Please provide your Location")
  
    public String getLocation() {
    return location;
  }

  public void setLocation(String location) {
    this.location = location;
  }

  public UserdataBody registrationDate(OffsetDateTime registrationDate) {
    this.registrationDate = registrationDate;
    return this;
  }

  /**
   * Takes time at which user has registered to the Website
   * @return registrationDate
   **/
  @Schema(description = "Takes time at which user has registered to the Website")
  
    @Valid
    public OffsetDateTime getRegistrationDate() {
    return registrationDate;
  }

  public void setRegistrationDate(OffsetDateTime registrationDate) {
    this.registrationDate = registrationDate;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserdataBody userdataBody = (UserdataBody) o;
    return Objects.equals(this.firstname, userdataBody.firstname) &&
        Objects.equals(this.lastname, userdataBody.lastname) &&
        Objects.equals(this.gender, userdataBody.gender) &&
        Objects.equals(this.phonenumber, userdataBody.phonenumber) &&
        Objects.equals(this.speciality, userdataBody.speciality) &&
        Objects.equals(this.location, userdataBody.location) &&
        Objects.equals(this.registrationDate, userdataBody.registrationDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(firstname, lastname, gender, phonenumber, speciality, location, registrationDate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserdataBody {\n");
    
    sb.append("    firstname: ").append(toIndentedString(firstname)).append("\n");
    sb.append("    lastname: ").append(toIndentedString(lastname)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    phonenumber: ").append(toIndentedString(phonenumber)).append("\n");
    sb.append("    speciality: ").append(toIndentedString(speciality)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    registrationDate: ").append(toIndentedString(registrationDate)).append("\n");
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
