package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByTypeOrderByCreatedAtDesc(Report.ReportType type);
    List<Report> findAllByOrderByCreatedAtDesc();
}