package com.skillsphere.skillsphere.controller;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.repository.CourseRepository;
import com.skillsphere.skillsphere.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.security.Principal;
import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Controller
public class StudentController {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public StudentController(UserRepository userRepository, CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping("/student")
    public String studentDashboard(Model model, Principal principal) {
        String email = principal.getName();

        User student = userRepository.findByEmail(email).orElse(null);
        if (student == null) {
            model.addAttribute("student", new User()); // prevent null pointer
            model.addAttribute("courses", courseRepository.findAll());
            model.addAttribute("enrolledCourses", List.of());
            return "student";
        }

        model.addAttribute("student", student);
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("enrolledCourses", student.getEnrolledCourses()); // add enrolled courses
        return "student";
    }


    @PostMapping("/student/enroll/{courseId}")
    public String enrollInCourse(@PathVariable Long courseId, Principal principal, RedirectAttributes redirectAttributes) {
        User student = userRepository.findByEmail(principal.getName()).orElse(null);
        if (student == null) {
            redirectAttributes.addFlashAttribute("error", "User not found.");
            return "redirect:/login";
        }

        Course course = courseRepository.findById(courseId).orElse(null);
        if (course == null) {
            redirectAttributes.addFlashAttribute("error", "Course not found.");
            return "redirect:/student";
        }

        // prevent double enrollment
        if (student.getEnrolledCourses().contains(course)) {
            redirectAttributes.addFlashAttribute("message", "Already enrolled in this course.");
            return "redirect:/student";
        }

        student.getEnrolledCourses().add(course);
        userRepository.save(student);

        redirectAttributes.addFlashAttribute("message", "Enrolled successfully!");
        return "redirect:/student";
    }

}
