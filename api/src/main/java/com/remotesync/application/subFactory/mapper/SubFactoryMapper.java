package com.remotesync.application.subFactory.mapper;

import com.remotesync.application.subFactory.record.response.RcSubFactoriesCapacityCountDTO;
import com.remotesync.application.subFactory.record.response.SubFactoryDropDownDTO;
import com.remotesync.domain.subFactory.model.SubFactory;
import com.remotesync.domain.subFactory.projection.SubFactoryProjection;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubFactoryMapper {
    SubFactoryDropDownDTO toSubFactoryDropDownDTO(SubFactoryProjection subFactoryProjection);
    SubFactoryDropDownDTO toSubFactoryDropDownDTO(SubFactory subFactory);
    RcSubFactoriesCapacityCountDTO toRcSubFactoriesCountDto(Long subFactoriesCount);
}
