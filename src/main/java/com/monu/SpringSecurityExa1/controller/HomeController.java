package com.monu.SpringSecurityExa1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String greet(){
        return "Hello KP";
    }

    @GetMapping("about")
    public String about(){
        return "about page";
    }
}
