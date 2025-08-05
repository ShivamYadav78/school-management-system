package com.management.School.management.system.service;

import com.management.School.management.system.entity.Teacher;
import com.management.School.management.system.repository.TeacherRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    @Autowired
    private  TeacherRepository repository;

    public Teacher save(Teacher t) {
        return repository.save(t);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Cacheable("teachers")
    public List<Teacher> findAll() {
        return repository.findAll();
    }
}

