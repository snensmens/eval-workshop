package com.stadtbild.backend.entities;

import com.stadtbild.backend.enums.ReportStatus;
import com.stadtbild.backend.enums.ReportType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "REPORTS"
)
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "REPORTID")
    private int reportId;
    @Column(name = "USERID")
    private int userId;
    @Column(name = "DATE_SENT")
    private LocalDateTime dateSent;
    @Column(name = "PHOTO")
    private String photo;
    @Column(name = "POS_LATITUDE")
    private String latitude;
    @Column(name = "POS_LONGITUDE")
    private String longitude;
    @Column(name = "ADDITIONAL_INFORMATION")
    private String additionalInformation;
    @Column(name = "REPORT_TYPE")
    @Enumerated(EnumType.STRING)
    private ReportType reportType;
    @Column(name = "REPORT_STATUS")
    @Enumerated(EnumType.STRING)
    private ReportStatus reportStatus;
    @Column(name = "ADDITIONAL_STATUS_INFORMATION")
    private String additionalStatusInformation;

    public Report() {}

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDateTime getDateSent() {
        return dateSent;
    }

    public void setDateSent(LocalDateTime dateSent) {
        this.dateSent = dateSent;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getAdditionalInformation() {
        return additionalInformation;
    }

    public void setAdditionalInformation(String additionalInformation) {
        this.additionalInformation = additionalInformation;
    }

    public ReportType getReportType() {
        return reportType;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public ReportStatus getReportStatus() {
        return reportStatus;
    }

    public void setReportStatus(ReportStatus reportStatus) {
        this.reportStatus = reportStatus;
    }

    public String getAdditionalStatusInformation() {
        return additionalStatusInformation;
    }

    public void setAdditionalStatusInformation(String additionalStatusInformation) {
        this.additionalStatusInformation = additionalStatusInformation;
    }
}
