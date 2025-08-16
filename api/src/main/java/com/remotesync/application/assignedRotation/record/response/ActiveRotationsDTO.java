package com.remotesync.application.assignedRotation.record.response;

import com.remotesync.domain.rotation.model.Rotation;
import com.remotesync.domain.user.model.User;

public record ActiveRotationsDTO(
        User user,
        Rotation rotation

) {
}
