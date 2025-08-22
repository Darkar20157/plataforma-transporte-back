package com.bussiness.rey.leon.plattaform.service.roles;

import com.bussiness.rey.leon.plattaform.model.users.Roles;

import java.util.List;

public interface RolesService {
    List<Roles> getAll();

    Roles getById(Long id);

    Roles create(Roles request);

    Roles update(Long id, Roles request);

    void delete(Long id);
}