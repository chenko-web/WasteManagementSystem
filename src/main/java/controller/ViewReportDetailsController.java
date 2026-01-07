package controller;

import entity.WasteReport;
import service.ReportService;
import java.io.IOException;
import javax.servlet.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ViewReportDetailsController extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if admin is logged in
        HttpSession session = request.getSession();
        if (session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin-login");
            return;
        }
        
        try {
            int reportId = Integer.parseInt(request.getParameter("reportId"));
            
            // Get report details
            WasteReport report = ReportService.getReportById(reportId);
            
            if (report != null) {
                request.setAttribute("report", report);
                request.getRequestDispatcher("/jsp/reportDetails.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/admin-dashboard?error=Report not found");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/admin-dashboard?error=" + e.getMessage());
        }
    }
}