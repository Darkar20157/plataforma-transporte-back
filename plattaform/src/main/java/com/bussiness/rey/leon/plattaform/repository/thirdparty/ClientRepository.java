package com.bussiness.rey.leon.plattaform.repository.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {
    // Puedes agregar métodos personalizados aquí si es necesario
}
