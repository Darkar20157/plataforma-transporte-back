package com.bussiness.rey.leon.plattaform.repository.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Owner;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.custom.OwnerRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long>, OwnerRepositoryCustom, JpaSpecificationExecutor {
    // Puedes agregar métodos personalizados aquí si es necesario
}
