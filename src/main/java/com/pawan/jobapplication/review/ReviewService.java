package com.pawan.jobapplication.review;

import java.util.List;

public interface ReviewService {
    boolean createReview(Long companyId, Review review);
    boolean updateReview(long companyId, long reviewId, Review review);
    boolean deleteReview(long companyId, long reviewId);
    List<Review> getAllReviews(long companyId);
    Review getReviewById(Long companyId, long reviewId);

}
