package org.example.service;

import org.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

/**
 * Author: abdallah-issakass
 */
@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
}
