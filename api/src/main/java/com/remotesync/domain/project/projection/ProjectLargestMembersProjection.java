package com.remotesync.domain.project.projection;

import com.remotesync.domain.project.enumeration.ProjectStatus;

import java.time.LocalDate;
import java.util.UUID;

public interface ProjectLargestMembersProjection {
    UUID getProjectId();

    String getLabel();

    String getTitre();

    ProjectStatus getStatus();

    LocalDate getDeadLine();
    LocalDate getStartDate();

    Long getUsersCount();
}
