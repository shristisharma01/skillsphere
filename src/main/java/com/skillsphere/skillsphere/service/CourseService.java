package com.skillsphere.skillsphere.service;
import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;

    public List<Course> listAll() { return courseRepository.findAll(); }
    public Course create(Course c) { return courseRepository.save(c); }
}
