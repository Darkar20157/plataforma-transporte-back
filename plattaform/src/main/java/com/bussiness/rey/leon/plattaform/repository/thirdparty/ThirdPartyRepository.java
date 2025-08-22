package com.bussiness.rey.leon.plattaform.repository.thirdparty;

import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.repository.thirdparty.custom.ThirdPartyRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThirdPartyRepository extends JpaRepository<ThirdParty, Long>, ThirdPartyRepositoryCustom {
    // Puedes agregar métodos personalizados aquí si es necesario
}
