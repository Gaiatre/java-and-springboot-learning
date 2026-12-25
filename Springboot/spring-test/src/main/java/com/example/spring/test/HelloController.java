package com.example.spring.test;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
;

@RestController//this class handles rest requests+ the returned values need to be written directly into the http response body
public class HelloController {
    @GetMapping("/hello")//when someone sends a get request to hello execute the method in it
    public String hello() {
        return "Hello world!";
    }
    @GetMapping("/gayatri")
    public String gayatri(){
        return "Gayatri is the coolest";
    }
    // @GetMapping("/student/{name}")
    //     public String getStudent(@PathVariable String name){
    //         return "Hello"+ name;
        
    // }
    
}
