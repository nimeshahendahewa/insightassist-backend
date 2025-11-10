package com.insightassist.insightassist_backend.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.insightassist.insightassist_backend.model.Report;
import com.insightassist.insightassist_backend.repository.ReportRepository;

@Service
public class ReportService {

    @Autowired
    private ReportRepository reportRepository;

    private final Path fileStorageLocation = Paths.get("uploads/reports").toAbsolutePath().normalize();

    public ReportService() {
        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new RuntimeException("Could not create upload directory", ex);
        }
    }

    public List<Report> getReportsByType(Report.ReportType type) {
        return reportRepository.findByTypeOrderByCreatedAtDesc(type);
    }

    public List<Report> getAllReports() {
        return reportRepository.findAllByOrderByCreatedAtDesc();
    }

    public Report uploadReport(MultipartFile file, String name, String description, Report.ReportType type, String createdBy) {
        try {
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation);

            Report report = new Report();
            report.setName(name);
            report.setDescription(description);
            report.setType(type);
            report.setFileName(file.getOriginalFilename());
            report.setFilePath(targetLocation.toString());
            report.setFileSize(file.getSize());
            report.setContentType(file.getContentType());
            report.setCreatedBy(createdBy);
            report.setCreatedAt(LocalDateTime.now());
            report.setUpdatedAt(LocalDateTime.now());

            return reportRepository.save(report);
        } catch (IOException ex) {
            throw new RuntimeException("Could not store file", ex);
        }
    }

    public byte[] downloadReport(Long reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Report not found"));

        try {
            Path filePath = Paths.get(report.getFilePath());
            return Files.readAllBytes(filePath);
        } catch (IOException ex) {
            throw new RuntimeException("File not found", ex);
        }
    }

    public void deleteReport(Long reportId, String userEmail) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Report not found"));

        // Check if the current user is the one who uploaded the report
        if (!report.getCreatedBy().equals(userEmail)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, 
                "You are not authorized to delete this report. Only the uploader can delete it."
            );
        }

        try {
            Files.deleteIfExists(Paths.get(report.getFilePath()));
            reportRepository.delete(report);
        } catch (IOException ex) {
            throw new RuntimeException("Could not delete file", ex);
        }
    }
}