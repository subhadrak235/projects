package com.recipeeasy.user_service.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name="users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "User ID", example = "12")
    private int userId;
    @Schema(description = "Email", example = "recipeasy@gmail.com")
    private String email;
    @Schema(description = "First Name", example = "Supraja")
    private String firstName;
    @Schema(description = "Last Name", example = "Kotha")
    private String lastName;
    @Schema(description = "Gender", example = "F")
    private String gender;
    @Schema(description = "Phone Number", example = "1234567890")
    private String phoneNumber;
    @Schema(description = "User Speciality", example = "Indian")
    private String userSpeciality;
    @Schema(description = "User Location", example = "Andhra")
    private String userLocation;
    @Schema(description = "Registration Date", example = "2023-07-26T06:08:07.127+00:00")
    private Timestamp registrationDate;
}
