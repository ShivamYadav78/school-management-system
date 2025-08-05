package com.management.School.management.system.controller;

import com.management.School.management.system.entity.Teacher;
import com.management.School.management.system.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
   @Autowired
    private TeacherService service;

    @PostMapping
    public Teacher save(@RequestBody Teacher t) {
        return service.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping
    public List<Teacher> all() {
        return service.findAll();
    }
}