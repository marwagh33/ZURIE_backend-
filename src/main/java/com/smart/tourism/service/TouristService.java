package com.smart.tourism.service;

import com.smart.tourism.model.Tourist;
import java.util.List;

public interface TouristService {
    Tourist save(Tourist item);
    List<Tourist> findAll();
    Tourist findById(Long id);
    Tourist update(Long id, Tourist item);
    void delete(Long id);
}
