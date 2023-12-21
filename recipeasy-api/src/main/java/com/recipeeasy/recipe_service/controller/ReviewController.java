package com.recipeeasy.recipe_service.controller;

import com.recipeeasy.recipe_service.dao.ReviewDaoImpl;
import com.recipeeasy.recipe_service.dto.Review;
import com.recipeeasy.recipe_service.model.Reviews;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipeasy")
@Tag(name = "Review Controller")
public class ReviewController {

    private ReviewDaoImpl reviewDaoImpl;
    @Autowired
    public ReviewController(ReviewDaoImpl reviewDaoImpl)
    {
        this.reviewDaoImpl = reviewDaoImpl;
    }

    @ApiResponse(responseCode = "200", description = "OK - Successfully retrieved required data")
    @GetMapping("/reviews")
    public ResponseEntity<List<Review>> displayReviews()
    {
        return ResponseEntity.ok(reviewDaoImpl.getReviews());

    }

    @ApiResponse(responseCode = "201", description = "Created - Data saved successfully")
    @PostMapping("/reviews")
    public ResponseEntity<String> saveReviews(@RequestBody Reviews reviews)
    {
        try {
            reviewDaoImpl.saveReview(reviews);
            return ResponseEntity.status(HttpStatus.CREATED).body("Your Review has been posted succesfully");
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error: An unexpected error occurred.");
        }
    }
}
