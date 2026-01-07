package dao;

import entity.Citizen;
import util.DBUtil;
import java.sql.*;

public class CitizenDAO {
    
    public static int saveCitizen(Citizen citizen) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int citizenId = -1;
        
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO citizen (name, email, phone, password) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, citizen.getName());
            pstmt.setString(2, citizen.getEmail());
            pstmt.setString(3, citizen.getPhone());
            String hashedPassword = util.PasswordHasher.hashPassword(citizen.getPassword());
            pstmt.setString(4, hashedPassword);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    citizenId = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                DBUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return citizenId;
    }

    public static Citizen findByEmail(String email) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Citizen citizen = null;
        
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM citizen WHERE email = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                citizen = new Citizen();
                citizen.setCitizenId(rs.getInt("citizen_id"));
                citizen.setName(rs.getString("name"));
                citizen.setEmail(rs.getString("email"));
                citizen.setPhone(rs.getString("phone"));
                citizen.setPassword(rs.getString("password"));
                citizen.setCreatedAt(rs.getTimestamp("created_at"));
            }
        } catch (SQLException e) {
            System.err.println("[CitizenDAO] Error finding citizen by email: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                DBUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return citizen;
    }
    
    // Find citizen by ID
    public static Citizen findById(int citizenId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Citizen citizen = null;
        
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM citizen WHERE citizen_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, citizenId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                citizen = new Citizen();
                citizen.setCitizenId(rs.getInt("citizen_id"));
                citizen.setName(rs.getString("name"));
                citizen.setEmail(rs.getString("email"));
                citizen.setPhone(rs.getString("phone"));
                citizen.setPassword(rs.getString("password"));
                citizen.setCreatedAt(rs.getTimestamp("created_at"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                DBUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return citizen;
    }
    
    // Check if email already exists
    public static boolean emailExists(String email) {
        return findByEmail(email) != null;
    }
}
