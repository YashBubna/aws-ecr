package com.example.awsDemo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping
    public String aws() {
        return "Welcome to AWS-ECR";
    }

}
