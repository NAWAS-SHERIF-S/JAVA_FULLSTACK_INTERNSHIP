package com.practice.student_hub.Controller;

import com.practice.student_hub.DTO.StudentDTO;
import com.practice.student_hub.Entity.Student;
import com.practice.student_hub.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    @PostMapping
    public String addStudent(@Valid @RequestBody StudentDTO dto) {
        return studentService.addStudent(dto);
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudentById(@PathVariable Integer id) {
        return studentService.deleteStudentById(id);
    }

    @GetMapping("/gender/{gender}")
    public List<Student> getStudentByGender(@PathVariable String gender) {
        return studentService.getStudentByGender(gender);
    }

    @GetMapping("/tech/{tech}")
    public List<Student> getStudentByTech(@PathVariable String tech) {
        return studentService.getStudentByTech(tech);
    }

    @GetMapping("/gender/{gender}/tech/{tech}")
    public List<Student> getStudentByGenderAndTech(@PathVariable String gender, @PathVariable String tech) {
        return studentService.getStudentByGenderAndTech(gender, tech);
    }

    @GetMapping("/filter")
    public List<Student> getStudentByGenAndTech(@RequestParam String gender, @RequestParam String tech) {
        return studentService.getStudentByGenAndTech(gender, tech);
    }

    @GetMapping("/name/{name}")
    public List<Student> getStudentByName(@PathVariable String name) {
        return studentService.getStudentByName(name);
    }

    @GetMapping("/sortByRollNo")
    public List<Student> getAllStudentsByRollNo() {
        return studentService.getAllStudentsByRollNo();
    }

    @PostMapping("/batch")
    public String addStudents(@Valid @RequestBody List<StudentDTO> dtos) {
        return studentService.addStudents(dtos);
    }
}
