package com.smart.tourism.service;

import com.smart.tourism.model.Review;
import java.util.List;

public interface ReviewService {
    Review save(Review item);
    List<Review> findAll();
    Review findById(Long id);
    Review update(Long id, Review item);
    void delete(Long id);
}
