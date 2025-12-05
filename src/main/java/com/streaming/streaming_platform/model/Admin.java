package com.streaming.streaming_platform.model;

import jakarta.persistence.*;

@Entity
@Table(name="admin")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admin_id")
    private long adminId;

    private String username;
    private String password;
    private String email;

    public Admin(){

    }

    public Admin(String username, String password, String email){
        this.username=username;
        this.password=password;
        this.email=email;

    }

    public long getId() {
        return adminId;
    }

    public void setId(long adminId) {
        this.adminId = adminId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
