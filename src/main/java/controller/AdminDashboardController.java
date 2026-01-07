package controller;

import entity.WasteReport;
import service.ReportService;
import java.io.IOException;
import java.util.List;
import javax.servlet.*;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AdminDashboardController extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if admin is logged in
        HttpSession session = request.getSession();
        if (session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin-login");
            return;
        }
        
        try {
            // Get filter parameter
            String statusFilter = request.getParameter("status");
            
            List<WasteReport> allReports;
            List<WasteReport> pendingReports;
            
            if (statusFilter != null && !statusFilter.isEmpty()) {
                allReports = ReportService.getReportsByStatus(statusFilter);
            } else {
                allReports = ReportService.getAllReports();
            }
            
            pendingReports = ReportService.getReportsByStatus("PENDING");
            
            // Set attributes
            request.setAttribute("allReports", allReports);
            request.setAttribute("pendingReports", pendingReports);
            request.setAttribute("statusFilter", statusFilter);
            
            request.getRequestDispatcher("/jsp/adminDashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/jsp/adminDashboard.jsp").forward(request, response);
        }
    }
}