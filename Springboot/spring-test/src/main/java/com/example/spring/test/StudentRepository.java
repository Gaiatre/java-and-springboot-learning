package com.example.spring.test;


import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {//reate a repository for Student entities, whose IDs are Intege

}

