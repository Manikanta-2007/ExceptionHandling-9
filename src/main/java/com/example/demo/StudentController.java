package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.StudentNotFoundException;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable String id) {
        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid input: Student ID must be a number");
        }

        if (studentId == 1) {
            return "Student ID: 1, Name: Manikanta, Department: CSE";
        } else if (studentId == 2) {
            return "Student ID: 2, Name: Rahul, Department: AI&DS";
        } else if (studentId == 3) {
            return "Student ID: 3, Name: Sneha, Department: CS&IT";
        } else {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }
    }
}