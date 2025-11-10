package com.skillsphere.skillsphere.controller;



import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Landing page redirects to login
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    // Access denied page
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied"; // optional template
    }
}
