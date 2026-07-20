package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private List<Course> courses = new ArrayList<>();
    private long currentId = 3;

    public CourseRepository() {
        // chuan bi it nhat 2 ban gi mau
        courses.add(new Course(1L, "Khoa hoc Java", "Active", 1L));
        courses.add(new Course(2L, "Khoa hoc Spring Boot", "Active", 2L));
    }
    
    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public Course create(Course course) {
        course.setId(currentId++);
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                course.setId(id);
                courses.set(i, course);
                return course;
            }
        }
        return null;
    }

    public boolean deleteById(Long id) {
        // xoa pban ghi
        return courses.removeIf(c -> c.getId().equals(id));
    }
}
