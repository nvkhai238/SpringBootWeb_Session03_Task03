package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private List<Instructor> instructors = new ArrayList<>();
    private long currentId = 3;

    public InstructorRepository() {
        // chuan bi 2 ban ghi cho model Instructor, sai chinh ta chut
        instructors.add(new Instructor(1L, "Nguyen Van A", "a@example.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "b@example.com"));
    }
    
    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(Long id) {
        return instructors.stream().filter(i -> i.getId().equals(id)).findFirst().orElse(null);
    }

    public Instructor create(Instructor instructor) {
        instructor.setId(currentId++);
        instructors.add(instructor);
        return instructor; // the hien them moi thnah cong
    }

    public Instructor update(Long id, Instructor updatedInstructor) {
        for (int i = 0; i < instructors.size(); i++) {
            if (instructors.get(i).getId().equals(id)) {
                updatedInstructor.setId(id);
                instructors.set(i, updatedInstructor);
                return updatedInstructor;
            }
        }
        return null; // ko tim thay ban gi de cap nhat
    }

    public boolean deleteById(Long id) {
        return instructors.removeIf(i -> i.getId().equals(id));
    }
}
