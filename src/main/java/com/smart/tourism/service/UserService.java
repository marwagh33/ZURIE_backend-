package com.smart.tourism.service;

import com.smart.tourism.model.User;
import java.util.List;

public interface UserService {
    User save(User item);
    List<User> findAll();
    User findById(Long id);
    User update(Long id, User item);
    void delete(Long id);
}
