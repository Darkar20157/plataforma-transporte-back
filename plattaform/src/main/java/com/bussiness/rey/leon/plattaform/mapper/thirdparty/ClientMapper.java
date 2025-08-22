package com.bussiness.rey.leon.plattaform.mapper.thirdparty;

import com.bussiness.rey.leon.plattaform.dto.thirdparty.AdministrativeRequest;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientListResponse;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Administrative;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { ThirdPartyMapper.class })
public interface ClientMapper {

    ClientMapper INTANCE = Mappers.getMapper(ClientMapper.class);

    Client toEntity(ClientRequest dto);

    ClientRequest toRequest(Client client);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Client entity, ClientRequest dto);

    ClientListResponse toResponseList(Client entity);

}
