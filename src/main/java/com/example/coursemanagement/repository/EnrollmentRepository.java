package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private List<Enrollment> enrollments = new ArrayList<>();
    private long currentId = 3;

    public EnrollmentRepository() {
        // chuan bi du lieu 2 bn ghi
        enrollments.add(new Enrollment(1L, "Hoc vien X", 1L));
        enrollments.add(new Enrollment(2L, "Hoc vien Y", 2L));
    }
    
    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Enrollment findById(Long id) {
        return enrollments.stream().filter(e -> e.getId().equals(id)).findFirst().orElse(null);
    }

    public Enrollment create(Enrollment enrollment) {
        enrollment.setId(currentId++);
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(Long id, Enrollment enrollment) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId().equals(id)) {
                enrollment.setId(id);
                enrollments.set(i, enrollment);
                return enrollment;
            }
        }
        return null;
    }

    public boolean deleteById(Long id) {
        return enrollments.removeIf(e -> e.getId().equals(id));
    }
}
