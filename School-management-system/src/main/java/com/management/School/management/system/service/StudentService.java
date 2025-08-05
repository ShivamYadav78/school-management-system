package com.management.School.management.system.service;

import com.management.School.management.system.entity.Student;
import com.management.School.management.system.repository.StudentRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    @Autowired
    private  StudentRepository repository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    public Student save(Student s) {
        return repository.save(s);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }


    @Cacheable("students")
    public List<Student> findAll() {
        System.out.println("Fetching from DB...");
        return repository.findAll();
    }

    public Student createStudent(Student student) {
        Student saved = studentRepository.save(student);
        kafkaProducerService.sendMessage("New student created: " + saved.getName());
        return saved;
    }
}