package com.example.spring.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringTestApplication {

    public static void main(String[] args) {

        ApplicationContext context =
            SpringApplication.run(SpringTestApplication.class, args);

        DeveloperService service = context.getBean(DeveloperService.class);//basically telling the IoC to give it the developer bean that its managing

        service.doWork();
    }
}