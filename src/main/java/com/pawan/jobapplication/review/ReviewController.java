package com.pawan.jobapplication.review;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/company/{companyId}")
public class ReviewController {
  private  ReviewService reviewService;

  public ReviewController(ReviewService reviewService) {
    this.reviewService = reviewService;
  }

  @GetMapping("/reviews")
  public ResponseEntity<List<Review>> getAllCompanyReviews(@PathVariable long companyId) {
    return new ResponseEntity<>(reviewService.getAllReviews(companyId), HttpStatus.OK);
}

@GetMapping("/reviews/{reviewId}")
  public ResponseEntity<Review> getCompanyReviewById(@PathVariable long companyId, @PathVariable long reviewId) {
    Review review = reviewService.getReviewById(companyId, reviewId);
    if (review != null) {
      return new ResponseEntity<>(review, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PutMapping("reviews/{reviewId}")
  public ResponseEntity<Review> updateCompanyReview(@PathVariable long companyId, @PathVariable long reviewId, @RequestBody Review review) {
    boolean status = reviewService.updateReview(companyId, reviewId, review);
    if (status) {
        return new ResponseEntity<>( HttpStatus.OK);
    } else {
      return new ResponseEntity<>( HttpStatus.NOT_FOUND);
    }
  }

  @DeleteMapping("reviews/{reviewId}")
  public ResponseEntity<Void> deleteCompanyReview(@PathVariable long companyId, @PathVariable long reviewId) {
    boolean status = reviewService.deleteReview(companyId, reviewId);
    if (status) {
      return new ResponseEntity<>(HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }
    @PostMapping("/reviews")
    public ResponseEntity<Review> createReview ( @PathVariable long companyId, @RequestBody Review review){
      boolean status = reviewService.createReview(companyId, review);
      if (status) {
        return new ResponseEntity<>(HttpStatus.CREATED);
      } else {
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
      }

    }}



