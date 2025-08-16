package com.remotesync.application.factory.record.response;

import com.remotesync.application.project.record.response.ProjectDashBoardDTO;
import com.remotesync.application.project.record.response.ProjectLargestMembersDTO;
import com.remotesync.application.report.record.response.ReportProjectionDTO;

import java.util.List;


public record RCDashBoardDTO(
        Long activeProjectCount,
        Long completedProjectCount,
        Long totalSites,
        Long totalCapacity,
        Long totalOnSiteAssociates,
        ProjectDashBoardDTO longestDurationProject,
        ProjectLargestMembersDTO largestMembersProject,
        List<ReportProjectionDTO> pendingReports

) {
}
