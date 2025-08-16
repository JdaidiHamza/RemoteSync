package com.remotesync.application.report.record.response;

import com.remotesync.domain.report.enumeration.ReportStatus;
import com.remotesync.domain.report.projection.ReportUserProjection;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReportProjectionDTO(
        UUID reportId,

        String title,

        String description,

        ReportStatus status,

        ReportUserProjection createdBy,

        LocalDateTime createdAt


) {
}
