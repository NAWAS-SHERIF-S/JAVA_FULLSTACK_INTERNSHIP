package com.practice.student_hub.Service;

import com.practice.student_hub.DTO.StudentDTO;
import com.practice.student_hub.Entity.Student;
import com.practice.student_hub.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepository;

    private Student mapToEntity(StudentDTO dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        student.setCourse(dto.getCourse());
        student.setGender(dto.getGender());
        student.setTech(dto.getTech());
        return student;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
        Optional<Student> studentOptional = studentRepository.findById(id);
        return studentOptional.orElse(null);
    }

    public String addStudent(StudentDTO dto) {
        studentRepository.save(mapToEntity(dto));
        return "Student added successfully";
    }

    public String deleteStudentById(Integer id) {
        studentRepository.deleteById(id);
        return "Student deleted successfully";
    }

    public String updateStudent(Integer id, Student student) {
        Optional<Student> studentOptional = studentRepository.findById(id);
        if (studentOptional.isPresent()) {
            studentOptional.get().setName(student.getName());
            studentOptional.get().setEmail(student.getEmail());
            studentOptional.get().setAge(student.getAge());
            studentOptional.get().setCourse(student.getCourse());
            studentOptional.get().setGender(student.getGender());
            studentOptional.get().setTech(student.getTech());
            studentRepository.save(studentOptional.get());
            return "Student updated successfully";
        }
        return "Student not found";
    }

    public List<Student> getStudentByGender(String gender) {
        return studentRepository.findByGender(gender);
    }

    public List<Student> getStudentByTech(String tech) {
        return studentRepository.findByTech(tech);
    }

    public List<Student> getStudentByGenderAndTech(String gender, String tech) {
        return studentRepository.findByGenderAndTech(gender, tech);
    }

    public List<Student> getStudentByGenAndTech(String gender, String tech) {
        return studentRepository.findByGenAndTech(gender, tech);
    }

    public List<Student> getStudentByName(String name) {
        return studentRepository.findByNameJpql(name);
    }

    public List<Student> getAllStudentsByRollNo() {
        return studentRepository.findAll(org.springframework.data.domain.Sort.by("rollNo"));
    }

    public String addStudents(List<StudentDTO> dtos) {
        dtos.forEach(dto -> studentRepository.save(mapToEntity(dto)));
        return "Students added successfully";
    }
}
