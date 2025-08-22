package com.bussiness.rey.leon.plattaform.repository.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface AdministrativeRepository extends JpaRepository<Administrative, Long>, JpaSpecificationExecutor {
    // Puedes agregar métodos personalizados aquí si es necesario
}
