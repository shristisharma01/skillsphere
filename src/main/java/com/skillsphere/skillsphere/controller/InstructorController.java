package com.skillsphere.skillsphere.controller;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.repository.CourseRepository;
import com.skillsphere.skillsphere.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Controller
public class InstructorController {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public InstructorController(UserRepository userRepository, CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping("/instructor")
    public String instructorDashboard(Model model, Principal principal) {
        String email = principal.getName();

        Optional<User> optionalInstructor = userRepository.findByEmail(email);
        if (optionalInstructor.isEmpty()) {
            model.addAttribute("instructor", new User());
            model.addAttribute("courses", List.of());
            return "instructor";
        }

        User instructor = optionalInstructor.get();
        // Fetch courses taught by this instructor
        List<Course> courses = courseRepository.findByInstructor(instructor);

        model.addAttribute("instructor", instructor);
        model.addAttribute("courses", courses);
        return "instructor";
    }
}
