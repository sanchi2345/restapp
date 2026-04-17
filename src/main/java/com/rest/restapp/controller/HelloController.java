package com.rest.restapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class HelloController {

    @GetMapping("/hello-world")
    public String hello() {
        System.out.println("API Hit!");
        return "Hello World from Spring Boot 🚀";
    }

    @GetMapping("/sanchi-app")
    public String sanchi() {
        System.out.println("API Hit!");
        return "Hi I am good";
    }
}
