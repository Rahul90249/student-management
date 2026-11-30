package com.example.student_management.controller;
import com.example.student_management.Student;
import com.example.student_management.Course;
import com.example.student_management.repository.CourseRepository;
import com.example.student_management.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
@RestController
public class HelloController {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    public HelloController(StudentRepository studentRepository, CourseRepository courseRepository) { this.studentRepository = studentRepository; this.courseRepository = courseRepository; }
    @GetMapping("/hello") public String hello() { return "Hello, Spring Boot!"; }
    @GetMapping("/student") public Student getStudent() { return new Student( "Rahul", "rahul@example.com"); }
    @GetMapping("/students") public List<Student> getStudents() { return studentRepository.findAll(); }
    @PostMapping("/students") public Student addStudent(@Valid @RequestBody Student student) { student.setId(null); return studentRepository.save(student); }
    @GetMapping("/students/{id}") public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        return studentRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/students/{id}") public ResponseEntity<Student> updateStudent(@PathVariable int id, @Valid @RequestBody Student updatedStudent) {
        return studentRepository.findById(id).map(student -> {
            student.setName(updatedStudent.getName()); student.setEmail(updatedStudent.getEmail());
            return ResponseEntity.ok(studentRepository.save(student));
        }).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/students/{id}") public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        if (!studentRepository.existsById(id)) return ResponseEntity.notFound().build();
        studentRepository.deleteById(id); return ResponseEntity.ok("Student deleted successfully");
    }
    @GetMapping("/students/search/name/{name}") public List<Student> searchByName(@PathVariable String name) { return studentRepository.findByName(name); }
    @GetMapping("/students/search/name/contains/{keyword}") public List<Student> searchByNameContaining(@PathVariable String keyword) { return studentRepository.findByNameContaining(keyword); }
    @GetMapping("/students/search/email/{email}") public List<Student> searchByEmail(@PathVariable String email) { return studentRepository.findByEmail(email); }
    @GetMapping("/students/page") public Page<Student> getStudentsPage(Pageable pageable) { return studentRepository.findAll(pageable); }
    @GetMapping("/students/sort/name") public List<Student> getStudentsSortedByName() { return studentRepository.findAll(Sort.by("name")); }
    @GetMapping("/courses") public List<Course> getCourses() { return courseRepository.findAll(); }
    @PostMapping("/students/{studentId}/courses") public ResponseEntity<Course> addCourseToStudent(@PathVariable int studentId, @RequestBody Course course) {
        return studentRepository.findById(studentId).map(student -> {
            course.setStudent(student); return ResponseEntity.ok(courseRepository.save(course));
        }).orElse(ResponseEntity.notFound().build());
    }
}
