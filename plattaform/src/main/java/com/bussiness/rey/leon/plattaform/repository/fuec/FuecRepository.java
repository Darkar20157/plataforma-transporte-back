package com.bussiness.rey.leon.plattaform.repository.fuec;

import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import com.bussiness.rey.leon.plattaform.repository.fuec.custom.FuecRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface FuecRepository extends JpaRepository<Fuec, Long>, JpaSpecificationExecutor, FuecRepositoryCustom {
}
