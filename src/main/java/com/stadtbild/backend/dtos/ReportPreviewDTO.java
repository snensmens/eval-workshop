package com.stadtbild.backend.dtos;

import com.stadtbild.backend.entities.Report;
import com.stadtbild.backend.enums.ReportStatus;
import com.stadtbild.backend.enums.ReportType;

import java.time.LocalDateTime;

public class ReportPreviewDTO {
    private int reportId;
    private LocalDateTime dateSent;
    private ReportType reportType;
    private ReportStatus reportStatus;

    public ReportPreviewDTO(
        int reportId,
        LocalDateTime dateSent,
        ReportType reportType,
        ReportStatus reportStatus
    ) {
        this.reportId = reportId;
        this.dateSent = dateSent;
        this.reportType = reportType;
        this.reportStatus = reportStatus;
    }

    public ReportPreviewDTO(Report report) {
        this(
            report.getReportId(),
            report.getDateSent(),
            report.getReportType(),
            report.getReportStatus()
        );
    }

    public int getReportId() {
        return reportId;
    }

    public LocalDateTime getDateSent() {
        return dateSent;
    }

    public ReportType getReportType() {
        return reportType;
    }

    public ReportStatus getReportStatus() {
        return reportStatus;
    }
}
