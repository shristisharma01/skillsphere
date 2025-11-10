package com.skillsphere.skillsphere.controller;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class AuthController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // your login.html
    }

    // Optional: login error message
    @GetMapping("/login-error")
    public String loginError(Model model) {
        model.addAttribute("loginError", true);
        return "login";
    }
}
