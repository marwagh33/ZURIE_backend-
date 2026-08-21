package com.smart.tourism.service;

import com.smart.tourism.model.Hotel;
import com.smart.tourism.repository.HotelRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {

    private final HotelRepository repository;

    public HotelServiceImpl(HotelRepository repository) {
        this.repository = repository;
    }

    @Override
    public Hotel save(Hotel item) {
        return repository.save(item);
    }

    @Override
    public List<Hotel> findAll() {
        return repository.findAll();
    }

    @Override
    public Hotel findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + id));
    }

    @Override
    public Hotel update(Long id, Hotel item) {
        Hotel existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Hotel not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
