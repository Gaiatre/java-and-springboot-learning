package com.example.spring.test;

import org.springframework.stereotype.Repository;

@Repository
public class DeveloperRepository {

    public void save() {
        System.out.println("Developer saved to database");
    }
}