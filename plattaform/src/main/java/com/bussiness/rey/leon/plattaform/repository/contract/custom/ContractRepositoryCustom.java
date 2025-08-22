package com.bussiness.rey.leon.plattaform.repository.contract.custom;

import com.bussiness.rey.leon.plattaform.model.contract.Contract;

import java.util.List;

public interface ContractRepositoryCustom {

    List<Contract> getByContractNro(String contractNumber);

    Contract getContractsByClient(Long clientId);

    Contract getLastContract();
}
