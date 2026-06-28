package com.pawan.jobapplication.review.impl;
import com.pawan.jobapplication.company.Company;
import com.pawan.jobapplication.company.CompanyService;
import com.pawan.jobapplication.review.Review;
import com.pawan.jobapplication.review.ReviewRepository;
import com.pawan.jobapplication.review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviewRepository;
    private final CompanyService companyService;

    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService = companyService;
    }

    @Override
    public List<Review> getAllReviews(long companyId) {
        List<Review>  review  = reviewRepository.findByCompanyId(companyId);
        return review;
    }

    @Override
    public boolean createReview(Long companyId, Review review) {
        Company company = companyService.findCompany(companyId);
        System.out.println(company);
        if (company !=null){
            review.setCompany(company);
            reviewRepository.save(review);
            return true;
        }

        return false;
    }

    @Override
    public Review getReviewById(Long companyId, long reviewId) {

        List<Review>  allReviews = reviewRepository.findByCompanyId(companyId);
        return allReviews.stream()
                .filter(review -> review.getId().equals(reviewId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean updateReview(long companyId, long reviewId, Review updatedReview) {
        List<Review> allReviews = reviewRepository.findByCompanyId(companyId);
        Review existingReview = allReviews.stream()
                .filter(review -> review.getId().equals(reviewId))
                .findFirst()
                .orElse(null);

        if (existingReview != null) {
            existingReview.setTitle(updatedReview.getTitle());
            existingReview.setDescription(updatedReview.getDescription());
            existingReview.setRating(updatedReview.getRating());
            reviewRepository.save(existingReview);
            return true;
        } else {
            return false;
        }
    }

    public boolean deleteReview(long companyId, long reviewId) {
        Company company = companyService.findCompany(companyId);
        boolean b = reviewRepository.existsById(reviewId);
        if (company != null && b){

            Review review =  reviewRepository.findById(reviewId).orElse(null);
            Company company2 = review.getCompany();

            companyService.updateCompany(company2, companyId);
            review.setCompany(null);
            reviewRepository.deleteById(reviewId);
            return true;

        }
        return false;
    }
}
