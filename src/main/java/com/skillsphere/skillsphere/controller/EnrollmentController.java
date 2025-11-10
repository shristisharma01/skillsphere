package com.skillsphere.skillsphere.controller;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.Enrollment;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.repository.CourseRepository;
import com.skillsphere.skillsphere.repository.EnrollmentRepository;
import com.skillsphere.skillsphere.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
@RequestMapping("/enroll")
public class EnrollmentController {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;

    @PostMapping("/{courseId}")
    public String enroll(@PathVariable Long courseId, @AuthenticationPrincipal UserDetails userDetails) {
        User student = userRepository.findByEmail(userDetails.getUsername()).orElseThrow();

        if (student.getRole() != com.skillsphere.skillsphere.model.Role.STUDENT) {
            return "redirect:/courses?error";
        }

        Course course = courseRepository.findById(courseId).orElseThrow();

        boolean alreadyEnrolled = enrollmentRepository.existsByCourseAndStudent(course, student);

        if (!alreadyEnrolled) {
            Enrollment e = Enrollment.builder()
                    .student(student)
                    .course(course)
                    .enrolledAt(LocalDateTime.now())
                    .build();
            enrollmentRepository.save(e);
        }

        return "redirect:/courses?success";
    }
}
