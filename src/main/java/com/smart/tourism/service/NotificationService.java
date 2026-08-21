package com.smart.tourism.service;

import com.smart.tourism.model.Notification;
import java.util.List;

public interface NotificationService {
    Notification save(Notification item);
    List<Notification> findAll();
    Notification findById(Long id);
    Notification update(Long id, Notification item);
    void delete(Long id);
}
