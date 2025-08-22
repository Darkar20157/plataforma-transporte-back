package com.bussiness.rey.leon.plattaform.repository.roles;

import com.bussiness.rey.leon.plattaform.model.users.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Long> {
    // Puedes agregar métodos personalizados aquí si es necesario
}
