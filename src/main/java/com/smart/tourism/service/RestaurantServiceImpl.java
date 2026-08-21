package com.smart.tourism.service;

import com.smart.tourism.model.Restaurant;
import com.smart.tourism.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantServiceImpl(RestaurantRepository repository) {
        this.repository = repository;
    }

    @Override
    public Restaurant save(Restaurant item) {
        return repository.save(item);
    }

    @Override
    public List<Restaurant> findAll() {
        return repository.findAll();
    }

    @Override
    public Restaurant findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
    }

    @Override
    public Restaurant update(Long id, Restaurant item) {
        Restaurant existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Restaurant not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
