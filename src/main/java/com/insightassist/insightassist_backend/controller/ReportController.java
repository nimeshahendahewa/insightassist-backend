package com.insightassist.insightassist_backend.controller;

import com.insightassist.insightassist_backend.model.Report;
import com.insightassist.insightassist_backend.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:3000")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping
    public ResponseEntity<List<Report>> getAllReports() {
        return ResponseEntity.ok(reportService.getAllReports());
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Report>> getReportsByType(@PathVariable Report.ReportType type) {
        return ResponseEntity.ok(reportService.getReportsByType(type));
    }

    @PostMapping("/upload")
    public ResponseEntity<Report> uploadReport(
            @RequestParam("file") MultipartFile file,
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("type") Report.ReportType type,
            @RequestParam("createdBy") String createdBy) {

        Report report = reportService.uploadReport(file, name, description, type, createdBy);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/download/{reportId}")
    public ResponseEntity<byte[]> downloadReport(@PathVariable Long reportId) {
        byte[] fileContent = reportService.downloadReport(reportId);
        Report report = reportService.getAllReports().stream()
                .filter(r -> r.getId().equals(reportId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Report not found"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", report.getFileName());
        headers.setContentLength(fileContent.length);

        return new ResponseEntity<>(fileContent, headers, HttpStatus.OK);
    }

    @DeleteMapping("/{reportId}")
    public ResponseEntity<Map<String, String>> deleteReport(
            @PathVariable Long reportId,
            @RequestHeader("User-Email") String userEmail) {
        
        reportService.deleteReport(reportId, userEmail);
        return ResponseEntity.ok(Map.of("message", "Report deleted successfully"));
    }
}