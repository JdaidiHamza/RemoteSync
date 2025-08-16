package com.remotesync.domain.report.projection;

import com.remotesync.domain.report.enumeration.ReportStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public interface ReportProjection {
     UUID getReportId();

     String getTitle();

     String getDescription();

     ReportStatus getStatus();

     ReportUserProjection getCreatedBy();


     LocalDateTime getCreatedAt();
}
