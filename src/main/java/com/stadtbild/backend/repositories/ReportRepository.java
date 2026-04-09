package com.stadtbild.backend.repositories;

import com.stadtbild.backend.entities.Report;
import com.stadtbild.backend.services.ReportService;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends CrudRepository<Report, Integer> {
    Report findByUserIdAndReportId(int userId, int reportId);
    List<Report> findAllByUserId(int userId);
}
