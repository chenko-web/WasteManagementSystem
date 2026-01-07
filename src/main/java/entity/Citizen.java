package entity;

import java.io.Serializable;
import java.util.Date;

public class Citizen implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int citizenId;
    private String name;
    private String email;
    private String phone;
    private String password;
    private Date createdAt;
    
    // Constructors
    public Citizen() {}
    
    public Citizen(String name, String email, String phone, String password) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }
    
    // Getters and Setters
    public int getCitizenId() { 
        return citizenId; 
    }
    
    public void setCitizenId(int citizenId) { 
        this.citizenId = citizenId; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public String getPhone() { 
        return phone; 
    }
    
    public void setPhone(String phone) { 
        this.phone = phone; 
    }
    
    public String getPassword() { 
        return password; 
    }
    
    public void setPassword(String password) { 
        this.password = password; 
    }
    
    public Date getCreatedAt() { 
        return createdAt; 
    }
    
    public void setCreatedAt(Date createdAt) { 
        this.createdAt = createdAt; 
    }
}