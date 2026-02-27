package com.example.studentsapp.controller;

import com.example.studentsapp.entity.Student;
import com.example.studentsapp.exception.StudentNotFoundException;
import com.example.studentsapp.exception.InvalidInputException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        // Check if id is numeric
        if (!id.matches("\\d+")) {
            throw new InvalidInputException("Student ID must be a number.");
        }

        Long studentId = Long.parseLong(id);

        // Dummy data
        if (studentId == 1) {
            return new Student(1L, "Rahul", "Computer Science");
        } else if (studentId == 2) {
            return new Student(2L, "Anjali", "Electronics");
        } else {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found.");
        }
    }
}