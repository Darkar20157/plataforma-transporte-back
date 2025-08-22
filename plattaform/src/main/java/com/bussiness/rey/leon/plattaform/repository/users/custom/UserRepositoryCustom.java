package com.bussiness.rey.leon.plattaform.repository.users.custom;

import com.bussiness.rey.leon.plattaform.model.users.User;

public interface UserRepositoryCustom {

    User findUserByUsername(String username);

    User findUsersByEmail(String email);
}
