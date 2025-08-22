package com.bussiness.rey.leon.plattaform.mapper.fuec;

import com.bussiness.rey.leon.plattaform.dto.fuec.FuecDetailResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecListResponse;
import com.bussiness.rey.leon.plattaform.dto.fuec.FuecRequest;
import com.bussiness.rey.leon.plattaform.mapper.contract.ContractMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.AdministrativeMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.DriverMapper;
import com.bussiness.rey.leon.plattaform.mapper.thirdparty.ProviderMapper;
import com.bussiness.rey.leon.plattaform.mapper.vehicle.VehicleMapper;
import com.bussiness.rey.leon.plattaform.model.fuec.Fuec;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {
        ContractMapper.class,
        VehicleMapper.class,
        AdministrativeMapper.class,
        ProviderMapper.class,
        DriverMapper.class
})
public interface FuecMapper {

    Fuec toEntity(FuecRequest dto);

    FuecRequest toRequest(Fuec entity);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Fuec entity, FuecRequest dto);

    FuecListResponse toResponseList(Fuec fuec);

    FuecDetailResponse toResponseDetail(Fuec fuec);

}
