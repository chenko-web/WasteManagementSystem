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

public class CitizenDashboardController extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if citizen is logged in
        HttpSession session = request.getSession();
        Integer citizenId = (Integer) session.getAttribute("citizenId");
        
        if (citizenId == null) {
            response.sendRedirect(request.getContextPath() + "/citizen-login");
            return;
        }
        
        try {
            // Get all reports by this citizen
            List<WasteReport> myReports = ReportService.getReportsByCitizen(citizenId);
            
            // Set attributes
            request.setAttribute("myReports", myReports);
            
            // Forward to dashboard page
            request.getRequestDispatcher("/jsp/citizenDashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading dashboard: " + e.getMessage());
            request.getRequestDispatcher("/jsp/citizenDashboard.jsp").forward(request, response);
        }
    }
}