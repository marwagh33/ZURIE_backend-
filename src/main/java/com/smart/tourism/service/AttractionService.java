package com.smart.tourism.service;

import com.smart.tourism.model.Attraction;
import java.util.List;

public interface AttractionService {
    Attraction save(Attraction item);
    List<Attraction> findAll();
    Attraction findById(Long id);
    Attraction update(Long id, Attraction item);
    void delete(Long id);
}
