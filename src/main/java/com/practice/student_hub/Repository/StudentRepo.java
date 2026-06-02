package com.practice.student_hub.Repository;

import com.practice.student_hub.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {
    List<Student> findByGender(String gender);
    List<Student> findByTech(String tech);
    List<Student> findByGenderAndTech(String gender, String tech);
    List<Student> findByName(String name);

    @Query(nativeQuery = true, value = "SELECT * FROM students WHERE gender = :gender AND tech = :tech")
    List<Student> findByGenAndTech(@Param("gender") String gender, @Param("tech") String tech);

    @Query("SELECT s FROM Student s WHERE s.name = :name")
    List<Student> findByNameJpql(@Param("name") String name);
}
