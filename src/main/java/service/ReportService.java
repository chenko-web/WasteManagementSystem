package service;

import entity.WasteReport;
import dao.WasteReportDAO;
import java.util.List;

public class ReportService {
    
    // Submit new report
    public static int submitReport(WasteReport report) {
        // Validate inputs
        if (report.getTitle() == null || report.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (report.getLatitude() == 0 || report.getLongitude() == 0) {
            throw new IllegalArgumentException("Location coordinates are required");
        }
        if (report.getCitizenId() <= 0) {
            throw new IllegalArgumentException("Citizen ID is required");
        }
        
        // Save to database
        int reportId = WasteReportDAO.saveReport(report);
        
        // Send email notification (optional)
        if (reportId > 0) {
            MailUtil.sendReportNotification(report);
        }
        
        return reportId;
    }
    
    // Get all reports
    public static List<WasteReport> getAllReports() {
        return WasteReportDAO.findAll();
    }
    
    // Get reports by status
    public static List<WasteReport> getReportsByStatus(String status) {
        return WasteReportDAO.findByStatus(status);
    }
    
    // Get reports by citizen
    public static List<WasteReport> getReportsByCitizen(int citizenId) {
        return WasteReportDAO.findByCitizenId(citizenId);
    }
    
    // Get report by ID
    public static WasteReport getReportById(int reportId) {
        return WasteReportDAO.findById(reportId);
    }
    
    // Update report status
    public static boolean updateReportStatus(int reportId, String newStatus) {
        if (!isValidStatus(newStatus)) {
            throw new IllegalArgumentException("Invalid status");
        }
        return WasteReportDAO.updateStatus(reportId, newStatus);
    }
    
    // Validate status
    private static boolean isValidStatus(String status) {
        return status.equals("PENDING") || 
               status.equals("IN_PROGRESS") || 
               status.equals("RESOLVED");
    }
}