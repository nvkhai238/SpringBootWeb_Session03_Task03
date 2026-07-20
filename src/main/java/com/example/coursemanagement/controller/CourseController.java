package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
        List<Course> data = courseService.getAllCourses();
        // dung API response wrapper de boc dl
        ApiResponse<List<Course>> response = new ApiResponse<>(true, "Lay danh sach khoa hoc thah cong", data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseById(id);
        if (course != null) {
            ApiResponse<Course> response = new ApiResponse<>(true, "Lay khoa hoc thanh cong", course);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Course> response = new ApiResponse<>(false, "Khong tim thay id nay", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course course) {
        if (course == null) {
            ApiResponse<Course> response = new ApiResponse<>(false, "Input bi loi", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Course created = courseService.createCourse(course);
        ApiResponse<Course> response = new ApiResponse<>(true, "Them khoa hoc thanh cog", created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        if (course == null) {
            ApiResponse<Course> response = new ApiResponse<>(false, "Du kieu hong hop le", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Course updated = courseService.updateCourse(id, course);
        if (updated != null) {
            ApiResponse<Course> response = new ApiResponse<>(true, "Update thah cong", updated);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Course> response = new ApiResponse<>(false, "K tim dc khoa hoc", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourseById(@PathVariable Long id) {
        Course deleted = courseService.deleteCourseById(id);
        if (deleted != null) {
            ApiResponse<Course> response = new ApiResponse<>(true, "Xoa roi nhe", deleted);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Course> response = new ApiResponse<>(false, "Xoa that bbai", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
