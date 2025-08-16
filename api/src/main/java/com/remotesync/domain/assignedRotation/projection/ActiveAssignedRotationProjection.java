package com.remotesync.domain.assignedRotation.projection;

import com.remotesync.domain.rotation.model.Rotation;
import com.remotesync.domain.user.projection.UserFullNameProjection;

public interface ActiveAssignedRotationProjection {
    UserFullNameProjection getUser();
    Rotation getRotation();
}
