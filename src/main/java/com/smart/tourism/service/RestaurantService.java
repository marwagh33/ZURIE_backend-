package com.smart.tourism.service;

import com.smart.tourism.model.Restaurant;
import java.util.List;

public interface RestaurantService {
    Restaurant save(Restaurant item);
    List<Restaurant> findAll();
    Restaurant findById(Long id);
    Restaurant update(Long id, Restaurant item);
    void delete(Long id);
}
