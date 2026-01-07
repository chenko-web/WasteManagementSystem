package controller;

import entity.WasteReport;
import service.ReportService;
import java.io.*;
import javax.servlet.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;


public class SubmitReportController extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if citizen is logged in
        HttpSession session = request.getSession();
        Integer citizenId = (Integer) session.getAttribute("citizenId");
        
        if (citizenId == null) {
            response.sendRedirect(request.getContextPath() + "/citizen-login?message=Please login to submit a report");
            return;
        }
        
        request.getRequestDispatcher("/jsp/submitReport.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if citizen is logged in
        HttpSession session = request.getSession();
        Integer citizenId = (Integer) session.getAttribute("citizenId");
        
        if (citizenId == null) {
            response.sendRedirect(request.getContextPath() + "/citizen-login");
            return;
        }
        
        try {
            // Get form parameters
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            String address = request.getParameter("address");
            double latitude = Double.parseDouble(request.getParameter("latitude"));
            double longitude = Double.parseDouble(request.getParameter("longitude"));
            
            // Handle file upload
            Part filePart = request.getPart("image");
            String imagePath = null;
            
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = System.currentTimeMillis() + "_" + getFileName(filePart);
                String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
                
                // Create uploads directory if it doesn't exist
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdir();
                }
                
                // Save file
                String filePath = uploadPath + File.separator + fileName;
                filePart.write(filePath);
                imagePath = "uploads/" + fileName;
            }
            
            // Create WasteReport object
            WasteReport report = new WasteReport(citizenId, title, description, address, latitude, longitude, imagePath);
            
            // Submit report using service layer
            int reportId = ReportService.submitReport(report);
            
            if (reportId > 0) {
                // Redirect to success page
                response.sendRedirect(request.getContextPath() + "/jsp/success.jsp?reportId=" + reportId);
            } else {
                request.setAttribute("error", "Failed to submit report. Please try again.");
                request.getRequestDispatcher("/jsp/submitReport.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/jsp/submitReport.jsp").forward(request, response);
        }
    }
    
    // Helper method to extract file name from Part
    private String getFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        String[] tokens = contentDisposition.split(";");
        for (String token : tokens) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "";
    }
}