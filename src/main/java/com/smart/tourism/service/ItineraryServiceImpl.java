package com.smart.tourism.service;

import com.smart.tourism.model.Itinerary;
import com.smart.tourism.repository.ItineraryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItineraryServiceImpl implements ItineraryService {

    private final ItineraryRepository repository;

    public ItineraryServiceImpl(ItineraryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Itinerary save(Itinerary item) {
        return repository.save(item);
    }

    @Override
    public List<Itinerary> findAll() {
        return repository.findAll();
    }

    @Override
    public Itinerary findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Itinerary not found with id: " + id));
    }

    @Override
    public Itinerary update(Long id, Itinerary item) {
        Itinerary existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Itinerary not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
