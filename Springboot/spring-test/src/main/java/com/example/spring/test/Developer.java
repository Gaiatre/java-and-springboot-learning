package com.example.spring.test;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Developer {
    
    @Autowired
    @Qualifier("desktop")//even though laptop is primary, qualifier tells it to assign desktop bean to the variable
    private Computer computer;//field injection, instead of needing a constructor or a setter, autowired directly finds the laptop bean and assigns it to the variable

    // public Developer(Laptop laptop) {//constructor injection
    //     this.laptop = laptop;//basically assigning the object to the variable u declared in line 9
    // }

    public void build() {
        computer.code();
    }
}