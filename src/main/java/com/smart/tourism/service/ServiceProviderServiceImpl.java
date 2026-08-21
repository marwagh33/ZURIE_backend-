package com.smart.tourism.service;

import com.smart.tourism.model.ServiceProvider;
import com.smart.tourism.repository.ServiceProviderRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceProviderServiceImpl implements ServiceProviderService {

    private final ServiceProviderRepository repository;

    public ServiceProviderServiceImpl(ServiceProviderRepository repository) {
        this.repository = repository;
    }

    @Override
    public ServiceProvider save(ServiceProvider item) {
        return repository.save(item);
    }

    @Override
    public List<ServiceProvider> findAll() {
        return repository.findAll();
    }

    @Override
    public ServiceProvider findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("ServiceProvider not found with id: " + id));
    }

    @Override
    public ServiceProvider update(Long id, ServiceProvider item) {
        ServiceProvider existing = findById(id);
        item.setId(existing.getId());
        return repository.save(item);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("ServiceProvider not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
