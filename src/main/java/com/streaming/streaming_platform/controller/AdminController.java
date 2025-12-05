package com.streaming.streaming_platform.controller;

import com.streaming.streaming_platform.model.Admin;
import com.streaming.streaming_platform.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private  AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService=adminService;
    }
    @GetMapping
    public List<Admin>getAllAdmins(){
        return adminService.getAllAdmins();
    }
    @PostMapping
    public Admin createAdmin(@RequestBody Admin admin){
        return adminService.createAdmin(admin);
    }

}
