package com.arka.arka_store;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class TestApp {

    @GetMapping
    public String hello(){
        return "Hello from Arka Store";
    }
}
