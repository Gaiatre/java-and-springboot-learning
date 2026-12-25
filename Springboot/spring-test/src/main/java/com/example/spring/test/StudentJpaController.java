package com.example.spring.test;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import java.util.Optional;


@RestController
public class StudentJpaController {

    private final StudentRepository studentRepository;

    public StudentJpaController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/jpa/students")
        public List<Student> getAllStudents() {
        return studentRepository.findAll();
}
    @PostMapping("/jpa/students")
        public Student addStudent(@RequestBody Student student) {
        return studentRepository.save(student);
        }
    @PutMapping("/jpa/students/{id}")
        public Student updateStudent(@PathVariable Integer id, @RequestBody Student student) {

            Student existingStudent = studentRepository.findById(id).get();

            existingStudent.setName(student.getName());
            existingStudent.setAge(student.getAge());

            return studentRepository.save(existingStudent);
        }
    @GetMapping("/jpa/students/{id}")
        public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {

            Optional<Student> result = studentRepository.findById(id);

            if (result.isPresent()) {
                return ResponseEntity.ok(result.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        }
    @DeleteMapping("/jpa/students/{id}")
        public String deleteStudent(@PathVariable Integer id) {
            studentRepository.deleteById(id);
            return "Student deleted successfully!";
        }
}