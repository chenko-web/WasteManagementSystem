package controller;

import service.ReportService;
import java.io.IOException;
import javax.servlet.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UpdateReportStatusController extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if admin is logged in
        HttpSession session = request.getSession();
        if (session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin-login");
            return;
        }
        
        try {
            int reportId = Integer.parseInt(request.getParameter("reportId"));
            String newStatus = request.getParameter("status");
            
            boolean success = ReportService.updateReportStatus(reportId, newStatus);
            
            if (success) {
                response.sendRedirect(request.getContextPath() + "/admin-dashboard?message=Status updated successfully");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin-dashboard?error=Failed to update status");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/admin-dashboard?error=" + e.getMessage());
        }
    }
}