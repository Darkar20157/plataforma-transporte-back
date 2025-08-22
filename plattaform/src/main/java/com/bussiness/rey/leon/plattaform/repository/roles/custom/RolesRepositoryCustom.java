package com.bussiness.rey.leon.plattaform.repository.roles.custom;

import com.bussiness.rey.leon.plattaform.model.users.Roles;

public interface RolesRepositoryCustom {

    Roles findRolesByUsername(String typeRole);
}
