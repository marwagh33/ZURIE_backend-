package com.smart.tourism.service;

import com.smart.tourism.model.ServiceProvider;
import java.util.List;

public interface ServiceProviderService {
    ServiceProvider save(ServiceProvider item);
    List<ServiceProvider> findAll();
    ServiceProvider findById(Long id);
    ServiceProvider update(Long id, ServiceProvider item);
    void delete(Long id);
}
