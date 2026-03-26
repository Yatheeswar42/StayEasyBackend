package com.project.stayeasy.service;

import com.project.stayeasy.model.Listing;
import com.project.stayeasy.model.Review;
import com.project.stayeasy.repository.ListingRepository;
import com.project.stayeasy.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final ListingRepository listingRepository;

    public ReviewService(ReviewRepository reviewRepository, ListingRepository listingRepository) {
        this.reviewRepository = reviewRepository;
        this.listingRepository = listingRepository;
    }

    @Transactional
    public Review addReview(Review review) {
        Review savedReview = reviewRepository.save(review);

        Listing listing = listingRepository.findById(review.getListingId())
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        List<String> reviewIds = listing.getReviewIds();
        if (reviewIds == null) {
            reviewIds = new ArrayList<>();
        }
        reviewIds.add(savedReview.getId());
        listing.setReviewIds(reviewIds);
        listingRepository.save(listing);

        return savedReview;
    }

    public List<Review> getReviewsByListing(String listingId) {
        return reviewRepository.findByListingId(listingId);
    }

    public List<Review> getReviewsByUser(String userId) {
        return reviewRepository.findByUserId(userId);
    }
}
