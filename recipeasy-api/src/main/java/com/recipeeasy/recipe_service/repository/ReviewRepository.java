package com.recipeeasy.recipe_service.repository;

import com.recipeeasy.recipe_service.dto.Review;
import com.recipeeasy.recipe_service.model.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ReviewRepository extends JpaRepository<Reviews,Integer> {
    @Query("select new com.recipeeasy.recipe_service.dto.Review(re.recipes.recipeId,re.reviewId,re.rating,re.reviewText,re.creationDate,re.users.userId) from Reviews re inner join re.recipes inner join re.users")
    List<Review> findReviews();
}
