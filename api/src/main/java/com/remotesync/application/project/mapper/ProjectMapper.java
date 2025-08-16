package com.remotesync.application.project.mapper;

import com.remotesync.application.project.record.request.AddProjectDTO;
import com.remotesync.application.project.record.request.UpdateProjectDTO;
import com.remotesync.application.project.record.response.*;
import com.remotesync.application.project.record.response.*;
import com.remotesync.domain.project.model.Project;
import com.remotesync.domain.project.projection.ProjectDashBoardProjection;
import com.remotesync.domain.project.projection.ProjectProjection;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectDTO toProjectDTO(Project project);
    RcProjectsCountDTO toProjectsCount(Long projectsCount);
    RcCompletedProjectsCountDTO toRcCompletedProjectsCountDTO(Long completedProjectsCount);
    RcActiveProjectsCountDTO toRcActiveProjectsCountDto(Long activeProjectsCount);
    Project toProject(AddProjectDTO projectDTO);
    Project toProject(UpdateProjectDTO updateProjectDTO);
    ProjectDropDownDTO toProjectDropDownDTO(ProjectProjection projectProjection);
    ProjectDropDownDTO toProjectDropDownDTO(Project project);
    ProjectDashBoardDTO toProjectDashBoardDTO(ProjectDashBoardProjection projectDashBoardProjection);

}

