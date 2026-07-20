package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.model.Enrollment;
import com.example.coursemanagement.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAllEnrollments() {
        List<Enrollment> data = enrollmentService.getAllEnrollments();
        ApiResponse<List<Enrollment>> response = new ApiResponse<>(true, "Lay tat ca dk hoc thanh cog", data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getEnrollmentById(@PathVariable Long id) {
        Enrollment enrollment = enrollmentService.getEnrollmentById(id);
        if (enrollment != null) {
            ApiResponse<Enrollment> response = new ApiResponse<>(true, "Tim thay enrollment", enrollment);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Enrollment> response = new ApiResponse<>(false, "Khon tim thay roi", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> createEnrollment(@RequestBody Enrollment enrollment) {
        if (enrollment == null) {
            ApiResponse<Enrollment> response = new ApiResponse<>(false, "Loi bad rquest", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Enrollment created = enrollmentService.createEnrollment(enrollment);
        ApiResponse<Enrollment> response = new ApiResponse<>(true, "Tao ds dang ki thah cong", created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> updateEnrollment(@PathVariable Long id, @RequestBody Enrollment enrollment) {
        if (enrollment == null) {
            ApiResponse<Enrollment> response = new ApiResponse<>(false, "Input si", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Enrollment updated = enrollmentService.updateEnrollment(id, enrollment);
        if (updated != null) {
            ApiResponse<Enrollment> response = new ApiResponse<>(true, "Edit thnah cong", updated);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Enrollment> response = new ApiResponse<>(false, "Not foud nha", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> deleteEnrollmentById(@PathVariable Long id) {
        Enrollment deleted = enrollmentService.deleteEnrollmentById(id);
        if (deleted != null) {
            ApiResponse<Enrollment> response = new ApiResponse<>(true, "Delete xog", deleted);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Enrollment> response = new ApiResponse<>(false, "Xoa lo loi", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
