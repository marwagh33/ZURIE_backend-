package com.smart.tourism.service;

import com.smart.tourism.model.Activity;
import java.util.List;

public interface ActivityService {
    Activity save(Activity item);
    List<Activity> findAll();
    Activity findById(Long id);
    Activity update(Long id, Activity item);
    void delete(Long id);
}
