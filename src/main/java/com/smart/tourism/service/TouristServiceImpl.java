package com.smart.tourism.service;

import com.smart.tourism.model.Tourist;
import com.smart.tourism.repository.TouristRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TouristServiceImpl implements TouristService {

    private final TouristRepository repository;

    public TouristServiceImpl(TouristRepository repository) {
        this.repository = repository;
    }

    @Override
    public Tourist save(Tourist item) {
        return repository.save(item);
    }

    @Override
    public List<Tourist> findAll() {
        return repository.findAll();
    }

    @Override
    public Tourist findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tourist not found with id: " + id));
    }

    @Override
    public Tourist update(Long id, Tourist item) {
        Tourist existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Tourist not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
