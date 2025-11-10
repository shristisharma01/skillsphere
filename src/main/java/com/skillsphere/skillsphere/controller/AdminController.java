package com.skillsphere.skillsphere.controller;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.repository.CourseRepository;
import com.skillsphere.skillsphere.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public AdminController(UserRepository userRepository, CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }


    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<User> users = userRepository.findAll();
        List<Course> courses = courseRepository.findAll();
        model.addAttribute("users", users);
        model.addAttribute("courses", courses);
        return "admin-dashboard"; // Must match admin-dashboard.html
    }


    @GetMapping("/courses/add")
    public String showAddCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "add-course"; // Must exist: templates/add-course.html
    }


    @PostMapping("/courses/add")
    public String addCourse(@ModelAttribute("course") Course course) {
        courseRepository.save(course);
        return "redirect:/admin/dashboard";
    }


    @GetMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
        }
        return "redirect:/admin/dashboard";
    }



    @GetMapping("/delete-user/{id}")
    public String deleteUser(@PathVariable Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
        return "redirect:/admin/dashboard";
    }


    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login?logout";
    }
}
