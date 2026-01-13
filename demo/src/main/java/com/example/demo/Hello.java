package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @GetMapping("/")

    public String greet(){
        return "This is the first time";
    }
    @GetMapping("/home")
    public String home(){
        return "This is my HomePage";
    }
    @GetMapping("/about")
    public String about(){
        return "My first page using spring boot";
    }
    @GetMapping("/topic")
    public String topic(){
        return "Spring Boot Basics";
    }
}
