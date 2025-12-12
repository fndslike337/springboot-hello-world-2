package com.example.demo2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello2Controller {

    @GetMapping("/")
    public String hello2() {
        return "Hello World-2 from Spring Boot 2.3!";
    }
}
