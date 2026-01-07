package controller;

import entity.Citizen;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import dao.CitizenDAO;
import util.PasswordHasher;
import java.io.IOException;
import javax.servlet.*;

public class CitizenLoginController extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/citizenLogin.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        try {
            // Attempt login
            Citizen citizen = CitizenDAO.findByEmail(email);
            
            if (citizen == null) {
                request.setAttribute("error", "Email not found");
                request.getRequestDispatcher("/jsp/citizenLogin.jsp").forward(request, response);
                return;
            }
            
            if (!PasswordHasher.verifyPassword(password, citizen.getPassword())) {
                request.setAttribute("error", "Invalid password");
                request.getRequestDispatcher("/jsp/citizenLogin.jsp").forward(request, response);
                return;
            }
            
            // Login successful, create session
            HttpSession session = request.getSession();
            session.setAttribute("citizen", citizen);
            session.setAttribute("citizenId", citizen.getCitizenId());
            session.setAttribute("citizenName", citizen.getName());
            session.setMaxInactiveInterval(30 * 60); // 30 minutes
            
            // Redirect to dashboard
            response.sendRedirect(request.getContextPath() + "/citizen-dashboard");
            
        } catch (Exception e) {
            System.err.println("[CitizenLoginServlet] Login error: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/jsp/citizenLogin.jsp").forward(request, response);
        }
    }
}
