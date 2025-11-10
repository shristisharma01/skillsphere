package com.skillsphere.skillsphere.repository;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructor(User instructor);
}
