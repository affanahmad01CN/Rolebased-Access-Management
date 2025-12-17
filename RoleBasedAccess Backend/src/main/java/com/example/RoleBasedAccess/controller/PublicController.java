package com.example.RoleBasedAccess.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/home")
    public String home() {
        return "Welcome to Public Home Page";
    }

    @GetMapping("/about")
    public String about() {
        return "About Us - Public Information";
    }
}