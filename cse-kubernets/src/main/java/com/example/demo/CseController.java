package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class CseController {

    @GetMapping("/csehome")
    public String rocks() {
        return "WELCOME TO CSE KUBERNETES";
    }
}