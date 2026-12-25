package com.example.spring.test;

import org.springframework.stereotype.Service;

@Service
public class DeveloperService {

    private final DeveloperRepository repository;

    public DeveloperService(DeveloperRepository repository) {
        this.repository = repository;
    }

    public void doWork() {
        System.out.println("Performing business logic...");
        repository.save();
    }
}