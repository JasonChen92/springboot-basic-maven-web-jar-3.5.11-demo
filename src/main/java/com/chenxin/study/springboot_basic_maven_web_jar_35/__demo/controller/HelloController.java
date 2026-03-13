package com.chenxin.study.springboot_basic_maven_web_jar_35.__demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello(){
        return "Hello Spring Boot!";
    }
}
