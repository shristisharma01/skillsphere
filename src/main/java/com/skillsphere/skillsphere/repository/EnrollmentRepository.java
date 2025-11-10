package com.skillsphere.skillsphere.repository;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.Enrollment;
import com.skillsphere.skillsphere.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByCourseAndStudent(Course course, User student);
    void deleteAllByCourse(Course course);
}


