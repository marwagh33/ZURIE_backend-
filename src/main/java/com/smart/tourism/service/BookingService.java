package com.smart.tourism.service;

import com.smart.tourism.model.Booking;
import java.util.List;

public interface BookingService {
    Booking save(Booking item);
    List<Booking> findAll();
    Booking findById(Long id);
    Booking update(Long id, Booking item);
    void delete(Long id);
}
