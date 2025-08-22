package com.bussiness.rey.leon.plattaform.service.users;

import com.bussiness.rey.leon.plattaform.dto.users.UserRequest;
import com.bussiness.rey.leon.plattaform.model.users.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    Page<User> getAll(Pageable pageable, String searchText);

    User getById(Long id);

    User getFindByUsername(String username);

    User create(UserRequest request);

    User update(Long id, UserRequest request);

    void delete(Long id);
}