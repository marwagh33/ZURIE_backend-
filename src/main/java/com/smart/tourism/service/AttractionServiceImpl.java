package com.smart.tourism.service;

import com.smart.tourism.model.Attraction;
import com.smart.tourism.repository.AttractionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttractionServiceImpl implements AttractionService {

    private final AttractionRepository repository;

    public AttractionServiceImpl(AttractionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Attraction save(Attraction item) {
        return repository.save(item);
    }

    @Override
    public List<Attraction> findAll() {
        return repository.findAll();
    }

    @Override
    public Attraction findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attraction not found with id: " + id));
    }

    @Override
    public Attraction update(Long id, Attraction item) {
        Attraction existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Attraction not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
