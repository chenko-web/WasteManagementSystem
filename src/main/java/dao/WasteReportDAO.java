package dao;

import entity.WasteReport;
import util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WasteReportDAO {
    
    // Save new waste report
    public static int saveReport(WasteReport report) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int reportId = -1;
        
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO waste_report (citizen_id, title, description, address, latitude, longitude, image_path, status) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setInt(1, report.getCitizenId());
            pstmt.setString(2, report.getTitle());
            pstmt.setString(3, report.getDescription());
            pstmt.setString(4, report.getAddress());
            pstmt.setDouble(5, report.getLatitude());
            pstmt.setDouble(6, report.getLongitude());
            pstmt.setString(7, report.getImagePath());
            pstmt.setString(8, report.getStatus());
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    reportId = rs.getInt(1);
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
        
        return reportId;
    }
    
    // Find report by ID with citizen information
    public static WasteReport findById(int reportId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        WasteReport report = null;
        
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT wr.*, c.name as citizen_name, c.email as citizen_email, c.phone as citizen_phone " +
                        "FROM waste_report wr " +
                        "LEFT JOIN citizen c ON wr.citizen_id = c.citizen_id " +
                        "WHERE wr.report_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, reportId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                report = mapResultSetToReport(rs);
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
        
        return report;
    }
    
    // Find all reports with citizen information
    public static List<WasteReport> findAll() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<WasteReport> reports = new ArrayList<>();
        
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT wr.*, c.name as citizen_name, c.email as citizen_email, c.phone as citizen_phone " +
                        "FROM waste_report wr " +
                        "LEFT JOIN citizen c ON wr.citizen_id = c.citizen_id " +
                        "ORDER BY wr.created_at DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                reports.add(mapResultSetToReport(rs));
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
        
        return reports;
    }
    
    // Find reports by status
    public static List<WasteReport> findByStatus(String status) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<WasteReport> reports = new ArrayList<>();
        
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT wr.*, c.name as citizen_name, c.email as citizen_email, c.phone as citizen_phone " +
                        "FROM waste_report wr " +
                        "LEFT JOIN citizen c ON wr.citizen_id = c.citizen_id " +
                        "WHERE wr.status = ? " +
                        "ORDER BY wr.created_at DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, status);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                reports.add(mapResultSetToReport(rs));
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
        
        return reports;
    }
    
    // Find reports by citizen ID
    public static List<WasteReport> findByCitizenId(int citizenId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<WasteReport> reports = new ArrayList<>();
        
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT wr.*, c.name as citizen_name, c.email as citizen_email, c.phone as citizen_phone " +
                        "FROM waste_report wr " +
                        "LEFT JOIN citizen c ON wr.citizen_id = c.citizen_id " +
                        "WHERE wr.citizen_id = ? " +
                        "ORDER BY wr.created_at DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, citizenId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                reports.add(mapResultSetToReport(rs));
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
        
        return reports;
    }
    
    // Update report status
    public static boolean updateStatus(int reportId, String newStatus) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE waste_report SET status = ?, updated_at = CURRENT_TIMESTAMP WHERE report_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, reportId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                DBUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return false;
    }
    
    // Helper method to map ResultSet to WasteReport
    private static WasteReport mapResultSetToReport(ResultSet rs) throws SQLException {
        WasteReport report = new WasteReport();
        report.setReportId(rs.getInt("report_id"));
        report.setCitizenId(rs.getInt("citizen_id"));
        report.setCitizenName(rs.getString("citizen_name"));
        report.setCitizenEmail(rs.getString("citizen_email"));
        report.setCitizenPhone(rs.getString("citizen_phone"));
        report.setTitle(rs.getString("title"));
        report.setDescription(rs.getString("description"));
        report.setAddress(rs.getString("address"));
        report.setLatitude(rs.getDouble("latitude"));
        report.setLongitude(rs.getDouble("longitude"));
        report.setImagePath(rs.getString("image_path"));
        report.setStatus(rs.getString("status"));
        report.setCreatedAt(rs.getTimestamp("created_at"));
        report.setUpdatedAt(rs.getTimestamp("updated_at"));
        return report;
    }
}