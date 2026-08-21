package com.smart.tourism.service;

import com.smart.tourism.model.Hotel;
import java.util.List;

public interface HotelService {
    Hotel save(Hotel item);
    List<Hotel> findAll();
    Hotel findById(Long id);
    Hotel update(Long id, Hotel item);
    void delete(Long id);
}
