package com.remotesync.application.assignedRotation.record.response;

import com.remotesync.domain.assignedRotation.enumeration.RotationAssignmentStatus;
import com.remotesync.domain.project.model.Project;
import com.remotesync.domain.rotation.model.Rotation;
import com.remotesync.domain.user.model.User;

import java.time.LocalDateTime;
import java.util.Date;

public record AssignedRotationDTO(
        User user,
        Rotation rotation,
        Project project,
        RotationAssignmentStatus rotationAssignmentStatus,
        Date overrideDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        User createdBy,
        User updatedBy
) {
}
