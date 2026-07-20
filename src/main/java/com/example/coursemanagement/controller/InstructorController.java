package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {
        List<Instructor> data = instructorService.getAllInstructors();
        // tra ve kieu ApiResponse boc ben ngoai, cmt sai chinh ta nhe
        ApiResponse<List<Instructor>> response = new ApiResponse<>(true, "Lay danh sach giang vien thanh cong", data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable Long id) {
        Instructor instructor = instructorService.getInstructorById(id);
        if (instructor != null) {
            ApiResponse<Instructor> response = new ApiResponse<>(true, "Tim thay giang vien", instructor);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Instructor> response = new ApiResponse<>(false, "Khong tim thay giang vien", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody Instructor instructor) {
        if (instructor == null) {
            ApiResponse<Instructor> response = new ApiResponse<>(false, "Du lieu ko hop le", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Instructor created = instructorService.createInstructor(instructor);
        ApiResponse<Instructor> response = new ApiResponse<>(true, "Tao moi giang vien thanh cong", created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(@PathVariable Long id, @RequestBody Instructor instructor) {
        if (instructor == null) {
            ApiResponse<Instructor> response = new ApiResponse<>(false, "Du lieu dau vao k hop le", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Instructor updated = instructorService.updateInstructor(id, instructor);
        if (updated != null) {
            ApiResponse<Instructor> response = new ApiResponse<>(true, "Cap nhat giang vien thanh cong", updated);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Instructor> response = new ApiResponse<>(false, "Ko tim thay pban ghi de sua", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructorById(@PathVariable Long id) {
        Instructor deleted = instructorService.deleteInstructorById(id);
        if (deleted != null) {
            ApiResponse<Instructor> response = new ApiResponse<>(true, "Da xoa thanh cong", deleted);
            return ResponseEntity.ok(response);
        }
        ApiResponse<Instructor> response = new ApiResponse<>(false, "Ko tim thay du lieu de xoa", null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
