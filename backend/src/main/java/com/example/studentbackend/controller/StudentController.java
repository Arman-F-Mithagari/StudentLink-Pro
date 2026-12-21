package com.example.studentbackend.controller;

import com.example.studentbackend.entity.Attendance;
import com.example.studentbackend.entity.Student;
import com.example.studentbackend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.orElse(null);
    }

    // Add new student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
    System.out.println("Received Student:");
    System.out.println("Roll Number: " + student.getRollNumber());
    System.out.println("Name: " + student.getName());
    System.out.println("Email: " + student.getEmail());
    System.out.println("Phone Number: " + student.getPhoneNumber());
    System.out.println("Course: " + student.getCourse());
    System.out.println("Semester: " + student.getSemester());
    System.out.println("Division: " + student.getDivision());

    return studentRepository.save(student);
    }
    

    // Update student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        Optional<Student> optionalStudent = studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setRollNumber(updatedStudent.getRollNumber());
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setPhoneNumber(updatedStudent.getPhoneNumber());
            student.setCourse(updatedStudent.getCourse());
            student.setSemester(updatedStudent.getSemester());
            student.setDivision(updatedStudent.getDivision());
            return studentRepository.save(student);
        } else {
            return null;
        }
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteStudent(@PathVariable Long id) {

        Map<String, String> response = new HashMap<>();

        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            response.put("message", "Student deleted successfully!");
            return ResponseEntity.ok(response);
        } else {
            response.put("message", "Student not found!");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    // public String deleteStudent(@PathVariable Long id) {
    // if (studentRepository.existsById(id)) {
    // studentRepository.deleteById(id);
    // return "Student deleted successfully!";
    // } else {
    // return "Student not found!";
    // }
    // }
}
