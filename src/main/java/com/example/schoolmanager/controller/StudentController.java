package com.example.schoolmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.schoolmanager.model.Student;
import com.example.schoolmanager.service.StudentService;

@RestController
@RequestMapping("/api/students") // 👉 BASE URL: http://localhost:8080/api/students
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentService service;

    // 1️⃣ Thêm sinh viên
    // POST http://localhost:8080/api/students
    // Body JSON: { "name": "...", "email": "...", "gender": "..." }
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    // 2️⃣ Xóa sinh viên theo ID
    // DELETE http://localhost:8080/api/students/1
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
    }

    // 3️⃣ Tìm sinh viên theo tên
    // GET http://localhost:8080/api/students/search?name=an
    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {
        return service.findByName(name);
    }

    // 4️⃣ Lấy sinh viên theo ID
    // GET http://localhost:8080/api/students/1
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    // 5️⃣ Lấy danh sách sinh viên
    // GET http://localhost:8080/api/students
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAll();
    }

    // 6️⃣ Cập nhật sinh viên
    // PUT http://localhost:8080/api/students/1
    // Body JSON: { "name": "...", "email": "...", "gender": "..." }
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        Student existing = service.getStudentById(id);
        if (existing != null) {
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setGender(student.getGender());
            return service.saveStudent(existing);
        }
        return null;
    }
}
