package com.bussiness.rey.leon.plattaform.mapper.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.DriverRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Driver;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { ThirdPartyMapper.class })
public interface DriverMapper {

    DriverMapper INSTANCE = Mappers.getMapper(DriverMapper.class);

    Driver toEntity(DriverRequest dto);

    DriverRequest toRequest(Driver entity);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Driver entity, DriverRequest dto);

    DriverListResponse toResponseList(Driver entity);
}
