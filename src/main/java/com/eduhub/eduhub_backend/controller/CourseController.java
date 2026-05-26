package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.CourseService;
import com.eduhub.eduhub_backend.component.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    // @Autowired - dependency injection
    private final CourseService courseService;
    private final StudentService studentService;

    public CourseController(CourseService courseService,
                            StudentService studentService){

        this.courseService = courseService;
        this.studentService = studentService;
    }

    @GetMapping("/course")
    public String getCourse(){

        return courseService.getCourse();

    }

    @GetMapping("/student")
    public String getStudent(){

        return studentService.getStudent();

    }
}