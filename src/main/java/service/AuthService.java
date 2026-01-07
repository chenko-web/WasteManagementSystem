package service;

import entity.Citizen;
import dao.CitizenDAO;

public class AuthService {
    
    // Citizen registration
    public static int registerCitizen(String name, String email, String phone, String password) {
        // Validate inputs
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }
        
        // Check if email already exists
        if (CitizenDAO.emailExists(email)) {
            throw new IllegalArgumentException("Email already registered");
        }
        
        // Create citizen object
        Citizen citizen = new Citizen(name, email, phone, password);
        
        // Save to database
        return CitizenDAO.saveCitizen(citizen);
    }
    
    // Citizen login
    public static Citizen loginCitizen(String email, String password) {
        // Validate inputs
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }
        
        // Find citizen by email
        Citizen citizen = CitizenDAO.findByEmail(email);
        
        if (citizen == null) {
            throw new IllegalArgumentException("Email not found");
        }
        
        // Verify password
        if (!citizen.getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid password");
        }
        
        return citizen;
    }
}