package com.example.spring.test;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class DeveloperController {

    @GetMapping("/developer")//same url different methods
    public String getDeveloper() {
        return "Developer details";
    }

    @PostMapping("/developer")
    public String addDeveloper() {
        return "Developer added";
    }

    @DeleteMapping("/developer")
    public String deleteDeveloper() {
        return "Developer deleted";
    }

    @GetMapping("/developer/details")
    public String getDev(@RequestParam String name, @RequestParam int age) {
        return "Developer name:" + name + ",Age" + age;
    }

    // @PostMapping("/student")
    // public String addStudent(@RequestBody Student student) {
    //     return "Name: " + student.getName() + "Age :" + student.getAge();
    //     //TODO: process POST request
        
    // }
    
    
}