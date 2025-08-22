package com.bussiness.rey.leon.plattaform.repository.contract;

import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import com.bussiness.rey.leon.plattaform.repository.contract.custom.ContractRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long>, ContractRepositoryCustom, JpaSpecificationExecutor {
    // Puedes agregar métodos personalizados aquí si es necesario
}
