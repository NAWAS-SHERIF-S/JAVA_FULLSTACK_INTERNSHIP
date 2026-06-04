package com.practice.student_hub.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Email should be valid")
    private String email;

    @Min(value = 1, message = "Age must be greater than 0")
    private int age;

    @NotBlank(message = "Course cannot be empty")
    private String course;

    @NotBlank(message = "Gender cannot be empty")
    private String gender;

    @NotBlank(message = "Tech cannot be empty")
    private String tech;
}
