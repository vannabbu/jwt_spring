package com.kshrd.demospringjwtpp.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestProduct {
    @GetMapping
    public String test(){
        return "Hello world " ;
    }
}
