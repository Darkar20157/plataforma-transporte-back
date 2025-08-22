package com.bussiness.rey.leon.plattaform.repository.fuec.custom;

import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;

public interface FuecRepositoryCustom {

    Fuec getLastFuecByContract(Long contractId);

    Fuec getFuecByCod(String fuecCod);
}
