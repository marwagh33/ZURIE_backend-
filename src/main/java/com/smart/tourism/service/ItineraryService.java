package com.smart.tourism.service;

import com.smart.tourism.model.Itinerary;
import java.util.List;

public interface ItineraryService {
    Itinerary save(Itinerary item);
    List<Itinerary> findAll();
    Itinerary findById(Long id);
    Itinerary update(Long id, Itinerary item);
    void delete(Long id);
}
