package entity;

import java.io.Serializable;
import java.util.Date;

public class WasteReport implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int reportId;
    private int citizenId;
    private String citizenName; // For display purposes
    private String citizenEmail; // For display purposes
    private String citizenPhone; // For display purposes
    private String title;
    private String description;
    private String address;
    private double latitude;
    private double longitude;
    private String imagePath;
    private String status;
    private Date createdAt;
    private Date updatedAt;
    
    // Constructors
    public WasteReport() {}
    
    public WasteReport(int citizenId, String title, String description, 
                       String address, double latitude, double longitude, String imagePath) {
        this.citizenId = citizenId;
        this.title = title;
        this.description = description;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.imagePath = imagePath;
        this.status = "PENDING";
    }
    
    // Getters and Setters
    public int getReportId() { 
        return reportId; 
    }
    
    public void setReportId(int reportId) { 
        this.reportId = reportId; 
    }
    
    public int getCitizenId() { 
        return citizenId; 
    }
    
    public void setCitizenId(int citizenId) { 
        this.citizenId = citizenId; 
    }
    
    public String getCitizenName() { 
        return citizenName; 
    }
    
    public void setCitizenName(String citizenName) { 
        this.citizenName = citizenName; 
    }
    
    public String getCitizenEmail() { 
        return citizenEmail; 
    }
    
    public void setCitizenEmail(String citizenEmail) { 
        this.citizenEmail = citizenEmail; 
    }
    
    public String getCitizenPhone() { 
        return citizenPhone; 
    }
    
    public void setCitizenPhone(String citizenPhone) { 
        this.citizenPhone = citizenPhone; 
    }
    
    public String getTitle() { 
        return title; 
    }
    
    public void setTitle(String title) { 
        this.title = title; 
    }
    
    public String getDescription() { 
        return description; 
    }
    
    public void setDescription(String description) { 
        this.description = description; 
    }
    
    public String getAddress() { 
        return address; 
    }
    
    public void setAddress(String address) { 
        this.address = address; 
    }
    
    public double getLatitude() { 
        return latitude; 
    }
    
    public void setLatitude(double latitude) { 
        this.latitude = latitude; 
    }
    
    public double getLongitude() { 
        return longitude; 
    }
    
    public void setLongitude(double longitude) { 
        this.longitude = longitude; 
    }
    
    public String getImagePath() { 
        return imagePath; 
    }
    
    public void setImagePath(String imagePath) { 
        this.imagePath = imagePath; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    public Date getCreatedAt() { 
        return createdAt; 
    }
    
    public void setCreatedAt(Date createdAt) { 
        this.createdAt = createdAt; 
    }
    
    public Date getUpdatedAt() { 
        return updatedAt; 
    }
    
    public void setUpdatedAt(Date updatedAt) { 
        this.updatedAt = updatedAt; 
    }
}