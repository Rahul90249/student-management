package com.example.student_management.repository;
import com.example.student_management.Course;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRepository extends JpaRepository<Course, Integer> {}
