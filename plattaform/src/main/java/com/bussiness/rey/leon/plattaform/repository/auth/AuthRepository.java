package com.bussiness.rey.leon.plattaform.repository.auth;

import com.bussiness.rey.leon.plattaform.model.users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends JpaRepository<User, Long> {
    // Puedes agregar métodos personalizados aquí si es necesario
}
