package com.ra.projectJavaService.service;

import com.ra.projectJavaService.model.dto.request.StudentDTO;
import com.ra.projectJavaService.model.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();
    Student findById(Long id);
    Student add(StudentDTO student);
    Student update(StudentDTO student, Long id);
    void delete(Long id);
}
