package com.smart.tourism.service;

import com.smart.tourism.model.Payment;
import java.util.List;

public interface PaymentService {
    Payment save(Payment item);
    List<Payment> findAll();
    Payment findById(Long id);
    Payment update(Long id, Payment item);
    void delete(Long id);
}
