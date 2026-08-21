package com.smart.tourism.service;

import com.smart.tourism.model.Review;
import com.smart.tourism.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repository;

    public ReviewServiceImpl(ReviewRepository repository) {
        this.repository = repository;
    }

    @Override
    public Review save(Review item) {
        return repository.save(item);
    }

    @Override
    public List<Review> findAll() {
        return repository.findAll();
    }

    @Override
    public Review findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
    }

    @Override
    public Review update(Long id, Review item) {
        Review existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Review not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
