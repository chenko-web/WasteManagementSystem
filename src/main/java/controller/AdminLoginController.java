package controller;

import entity.Admin;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import dao.AdminDAO;
import java.io.IOException;
import javax.servlet.*;

public class AdminLoginController extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        System.out.println("========================================");
        System.out.println("[AdminLogin] LOGIN ATTEMPT");
        System.out.println("========================================");
        System.out.println("[AdminLogin] Username from form: '" + username + "'");
        System.out.println("[AdminLogin] Password from form: '" + password + "'");
        
        try {
            // Find admin by username (no hashing - plain text comparison)
            Admin admin = AdminDAO.findByUsername(username);
            
            System.out.println("[AdminLogin] ========================================");
            
            if (admin != null) {
                System.out.println("[AdminLogin] ✓ Admin found!");
                System.out.println("[AdminLogin] Stored password: '" + admin.getPassword() + "'");
                System.out.println("[AdminLogin] Checking password match...");
                
                // Plain text password comparison
                if (admin.getPassword().equals(password)) {
                    System.out.println("[AdminLogin] ✓ PASSWORD MATCH! Login successful");
                    
                    // Set session
                    HttpSession session = request.getSession();
                    session.setAttribute("admin", admin);
                    session.setAttribute("adminId", admin.getAdminId());
                    session.setAttribute("adminUsername", admin.getUsername());
                    session.setMaxInactiveInterval(30 * 60); // 30 minutes
                    
                    System.out.println("[AdminLogin] ✓ Session created for admin: " + username);
                    System.out.println("========================================");
                    
                    response.sendRedirect(request.getContextPath() + "/admin-dashboard");
                } else {
                    System.out.println("[AdminLogin] ✗ PASSWORD MISMATCH!");
                    System.out.println("========================================");
                    
                    request.setAttribute("error", "Invalid username or password");
                    request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
                }
            } else {
                System.out.println("[AdminLogin] ✗ Admin NOT found!");
                System.out.println("========================================");
                
                request.setAttribute("error", "Invalid username or password");
                request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("[AdminLogin] ✗ EXCEPTION OCCURRED!");
            System.out.println("[AdminLogin] Error: " + e.getMessage());
            System.out.println("========================================");
            
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
        }
    }
}
