package com.kluef.fsad.exam;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "department")
public class Department {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String name;
    private String description;
    
    @Temporal(TemporalType.DATE)
    private Date createdDate;
    
    private String status;

    // Constructors
    public Department() {}
    
    public Department(String name, String description, Date createdDate, String status) {
        this.name = name;
        this.description = description;
        this.createdDate = createdDate;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}