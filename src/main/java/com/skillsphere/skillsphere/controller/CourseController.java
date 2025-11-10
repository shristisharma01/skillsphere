package com.skillsphere.skillsphere.controller;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.Role;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.repository.CourseRepository;
import com.skillsphere.skillsphere.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;
    @GetMapping("/courses")
    public String coursesList(Model model) {
        List<Course> courses = courseRepository.findAll();
        model.addAttribute("courses", courses);

        List<User> instructors = userRepository.findByRole(Role.INSTRUCTOR);
        model.addAttribute("instructors", instructors);

        return "courses";
    }

    @PostMapping("/courses/add")
    public String addCourse(@ModelAttribute("course") Course course, @RequestParam Long instructorId) {
        User instructor = userRepository.findById(instructorId).orElseThrow();
        course.setInstructor(instructor);
        courseRepository.save(course);
        return "redirect:/courses";
    }
}
