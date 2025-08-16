package com.remotesync.application.report.mapper;

import com.remotesync.application.report.record.request.CreateAssociateReportDTO;
import com.remotesync.application.report.record.response.ReportDTO;
import com.remotesync.domain.report.model.Report;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReportMapper {
    ReportDTO toReportDTO(Report report);
    //ReportProjectionDTO toReportProjectionDTO(ReportProjection reportProjection);

    Report toAssociateReport(CreateAssociateReportDTO createAssociateReportDTO);
}
