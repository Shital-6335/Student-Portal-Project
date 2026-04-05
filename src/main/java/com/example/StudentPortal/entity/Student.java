package com.example.StudentPortal.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "students")
public class Student {

    @Id
    private String id; // MongoDB unique ID
    
    // These match your React formData keys exactly
    private String studentId;
    private String fullName;
    private String email;
    private String course;
    private String dob;
    private String caste;
    private String city;
    private String state;
    private String phone;
    private String reason;
    
    // Status field for your Admin Dashboard
    private String status = "PENDING"; 

    // --- 1. No-Argument Constructor ---
    public Student() {
    }

    // --- 2. All-Arguments Constructor ---
    public Student(String id, String studentId, String fullName,String email, String course, 
                   String dob, String caste, String city, String state, 
                   String phone, String reason, String status) {
        this.id = id;
        this.studentId = studentId;
        this.fullName = fullName;
        this.email=email;
        this.course = course;
        this.dob = dob;
        this.caste = caste;
        this.city = city;
        this.state = state;
        this.phone = phone;
        this.reason = reason;
        this.status = status;
    }

    // --- 3. Getters and Setters ---

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getCaste() { return caste; }
    public void setCaste(String caste) { this.caste = caste; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

	
	}
