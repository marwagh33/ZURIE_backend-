package com.smart.tourism.service;

import com.smart.tourism.model.Activity;
import com.smart.tourism.repository.ActivityRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ActivityServiceImpl implements ActivityService {

    private final ActivityRepository repository;

    public ActivityServiceImpl(ActivityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Activity save(Activity item) {
        return repository.save(item);
    }

    @Override
    public List<Activity> findAll() {
        return repository.findAll();
    }

    @Override
    public Activity findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Activity not found with id: " + id));
    }

    @Override
    public Activity update(Long id, Activity item) {
        Activity existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Activity not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
