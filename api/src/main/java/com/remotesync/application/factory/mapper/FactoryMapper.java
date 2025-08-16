package com.remotesync.application.factory.mapper;

import com.remotesync.application.factory.record.response.FactoryDropDownDTO;
import com.remotesync.application.factory.record.response.RcFactoriesCountDTO;
import com.remotesync.domain.factory.model.Factory;
import com.remotesync.domain.factory.projection.FactoryProjection;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FactoryMapper {
    FactoryDropDownDTO toFactoryDropDownDTO(FactoryProjection factoryProjection);
    FactoryDropDownDTO toFactoryDropDownDTO(Factory factory);
    RcFactoriesCountDTO toRcFactoriesCountDTO(Long factoriesCount);
}
