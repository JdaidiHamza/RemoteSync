package com.remotesync.application.assignedRotation.mapper;

import com.remotesync.application.assignedRotation.record.response.AssignedRotationDTO;
import com.remotesync.application.assignedRotation.record.response.RcCountCurrentAssociateOnSiteDTO;
import com.remotesync.domain.assignedRotation.model.AssignedRotation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AssignedRotationMapper {
    AssignedRotationDTO toAssignedRotationDTO(AssignedRotation assignedRotation);
    RcCountCurrentAssociateOnSiteDTO toRcCountCurrentAssociateOnSite(Long countCurrentAssociateOnSite);
}
