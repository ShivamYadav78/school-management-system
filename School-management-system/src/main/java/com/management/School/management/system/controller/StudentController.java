package com.management.School.management.system.controller;

import com.management.School.management.system.entity.Student;
import com.management.School.management.system.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
@Autowired
    private  StudentService service;

    @PostMapping
    public Student save(@RequestBody Student s) {
        return service.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping
    public List<Student> all() {
        return service.findAll();
    }
}