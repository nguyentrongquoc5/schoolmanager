package com.example.schoolmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.schoolmanager.service.StudentService;

@Controller
@RequestMapping("/students") // 👉 BASE URL: http://localhost:8080/students
public class StudentViewController {

    @Autowired
    private StudentService studentService;

    // 1️⃣ Trang danh sách sinh viên
    // GET http://localhost:8080/students
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAll());
        return "students"; // students.html
    }

    // 2️⃣ Tìm sinh viên theo tên (giao diện)
    // GET http://localhost:8080/students/search?name=an
    @GetMapping("/search")
    public String search(@RequestParam String name, Model model) {
        model.addAttribute("students", studentService.findByName(name));
        model.addAttribute("keyword", name);
        return "students"; // students.html
    }

    // 3️⃣ Trang chi tiết sinh viên
    // GET http://localhost:8080/students/view/1
    @GetMapping("/view/{id}")
    public String viewStudent(@PathVariable int id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "student-detail"; // student-detail.html
    }
}
