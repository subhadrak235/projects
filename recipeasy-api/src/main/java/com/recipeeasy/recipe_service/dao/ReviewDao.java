package com.recipeeasy.recipe_service.dao;

import com.recipeeasy.recipe_service.dto.Review;
import com.recipeeasy.recipe_service.model.Reviews;

import java.util.List;

public interface ReviewDao {
    List<Review> getReviews();
    void saveReview(Reviews reviews);
}
