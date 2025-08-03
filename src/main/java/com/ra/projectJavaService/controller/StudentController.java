package com.ra.projectJavaService.controller;

import com.ra.projectJavaService.model.dto.request.MentorDTO;
import com.ra.projectJavaService.model.dto.request.StudentDTO;
import com.ra.projectJavaService.model.dto.response.APIResponse;
import com.ra.projectJavaService.model.entity.Mentor;
import com.ra.projectJavaService.model.entity.Student;
import com.ra.projectJavaService.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
//@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<APIResponse<Student>> add(@Valid @RequestBody StudentDTO studentDTO) {
        Student newStudent = studentService.add(studentDTO);
        return ResponseEntity.status(201).body(
                APIResponse.<Student>builder().message("Đăng ký sinh viên thành công").data(newStudent).success(true).timestamp(LocalDateTime.now()).build());
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Student>>> getAll() {
        return ResponseEntity.ok(
                APIResponse.<List<Student>>builder()
                        .message("Lấy danh sách sinh viên dùng thành công")
                        .success(true)
                        .data(studentService.findAll())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Student>> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(
                APIResponse.<Student>builder()
                        .message("Lấy thông tin sinh viên viên thành công")
                        .success(true)
                        .data(studentService.findById(id))
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<APIResponse<Student>> updateUser(@PathVariable Long id, @RequestBody StudentDTO dto) {
        return ResponseEntity.ok(
                APIResponse.<Student>builder()
                        .message("Cập nhập sinh viên thành công")
                        .success(true)
                        .data(studentService.update(dto, id))
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<Void>> deleteUser(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.ok(
                APIResponse.<Void>builder()
                        .message("Xóa sinh viên dùng thành công")
                        .success(true)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}
