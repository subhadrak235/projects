package com.recipeeasy.recipe_service.dao;

import com.recipeeasy.recipe_service.dto.Review;
import com.recipeeasy.recipe_service.model.Reviews;
import com.recipeeasy.recipe_service.repository.ReviewRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class ReviewDaoImpl implements ReviewDao {
    private ReviewRepository reviewRepository;
    public ReviewDaoImpl(ReviewRepository reviewRepository)
    {
        this.reviewRepository=reviewRepository;
    }
    @Override
    public List<Review> getReviews() {
        return reviewRepository.findReviews();
    }

    @Override
    public void saveReview(Reviews reviews) {
        reviewRepository.save(reviews);
    }

}
