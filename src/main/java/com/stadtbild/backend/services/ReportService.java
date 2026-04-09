package com.stadtbild.backend.services;

import com.stadtbild.backend.dtos.ReportDTO;
import com.stadtbild.backend.dtos.ReportPreviewDTO;
import com.stadtbild.backend.entities.Report;
import com.stadtbild.backend.enums.ReportStatus;
import com.stadtbild.backend.models.LatLng;
import com.stadtbild.backend.repositories.ReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {
    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public ReportDTO getReportDetails(int userId, int reportId) {
        Report report =  reportRepository.findByUserIdAndReportId(userId, reportId);

        return new ReportDTO(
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

    public List<ReportPreviewDTO> getReportPreviews(int userId) {
        List<Report> reports = reportRepository.findAllByUserId(userId);

        return reports.stream()
            .map(report -> new ReportPreviewDTO(
                report.getReportId(),
                report.getDateSent(),
                report.getReportType(),
                report.getReportStatus()
            )
        ).toList();
    }

    public void createNewReport(ReportDTO reportDTO) {
        Report newReport = new Report();
        newReport.setReportId(reportDTO.getReportId());
        newReport.setUserId(reportDTO.getUserId());
        newReport.setDateSent(reportDTO.getDateSent());
        newReport.setPhoto(reportDTO.getPhoto());
        newReport.setLatitude(String.valueOf(reportDTO.getPosition().latitude));
        newReport.setLongitude(String.valueOf(reportDTO.getPosition().longitude));
        newReport.setAdditionalInformation(reportDTO.getAdditionalInformation());
        newReport.setReportType(reportDTO.getReportType());
        newReport.setReportStatus(ReportStatus.received);
        newReport.setAdditionalStatusInformation(reportDTO.getAdditionalStatusInformation());

        reportRepository.save(newReport);
    }
}
