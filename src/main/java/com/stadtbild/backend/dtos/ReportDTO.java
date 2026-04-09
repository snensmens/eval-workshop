package com.stadtbild.backend.dtos;

import com.stadtbild.backend.entities.Report;
import com.stadtbild.backend.enums.ReportStatus;
import com.stadtbild.backend.enums.ReportType;
import com.stadtbild.backend.models.LatLng;

import java.time.LocalDateTime;

public class ReportDTO {
    private int reportId;
    private int userId;
    private LocalDateTime dateSent;
    private String photo;
    private LatLng position;
    private String additionalInformation;
    private ReportType reportType;
    private ReportStatus reportStatus;
    private String additionalStatusInformation;

    public ReportDTO(
        int reportId,
        int userId,
        LocalDateTime dateSent,
        String photo,
        LatLng position,
        String additionalInformation,
        ReportType reportType,
        ReportStatus reportStatus,
        String additionalStatusInformation
    ) {
        this.reportId = reportId;
        this.dateSent = dateSent;
        this.photo = photo;
        this.position = position;
        this.additionalInformation = additionalInformation;
        this.reportType = reportType;
        this.reportStatus = reportStatus;
        this.additionalStatusInformation = additionalStatusInformation;
        this.userId = userId;
    }

    public ReportDTO(Report report) {
        this(
            report.getReportId(),
            report.getUserId(),
            report.getDateSent(),
            report.getPhoto(),
            new LatLng(
                Double.parseDouble(report.getLatitude()),
                Double.parseDouble(report.getLongitude())
            ),
            report.getAdditionalInformation(),
            report.getReportType(),
            report.getReportStatus(),
            report.getAdditionalStatusInformation()
        );
    }

    public int getReportId() {
        return reportId;
    }

    public LocalDateTime getDateSent() {
        return dateSent;
    }

    public String getPhoto() {
        return photo;
    }

    public LatLng getPosition() {
        return position;
    }

    public String getAdditionalInformation() {
        return additionalInformation;
    }

    public ReportType getReportType() {
        return reportType;
    }

    public ReportStatus getReportStatus() {
        return reportStatus;
    }

    public String getAdditionalStatusInformation() {
        return additionalStatusInformation;
    }

    public int getUserId() {
        return userId;
    }
}
