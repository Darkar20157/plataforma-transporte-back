package com.bussiness.rey.leon.plattaform.mapper.contract;

import com.bussiness.rey.leon.plattaform.dto.contract.ContractDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractListResponse;
import com.bussiness.rey.leon.plattaform.dto.contract.ContractRequest;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.AdministrativeMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ClientMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ThirdPartyMapper;
import com.bussiness.rey.leon.plattaform.mapper.vehicle.VehicleMapper;
import com.bussiness.rey.leon.plattaform.model.contract.Contract;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = {
        ClientMapper.class,
        AdministrativeMapper.class,
        ThirdPartyMapper.class,
        VehicleMapper.class
})
public interface ContractMapper {

    ContractMapper INSTANCE = Mappers.getMapper(ContractMapper.class);

    Contract toEntity(ContractRequest dto);

    ContractRequest toRequest(Contract entity);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Contract entity, ContractRequest dto);

    ContractListResponse toResponseList(Contract contract);

    ContractDetailResponse toResponseDetail(Contract contract);
}
