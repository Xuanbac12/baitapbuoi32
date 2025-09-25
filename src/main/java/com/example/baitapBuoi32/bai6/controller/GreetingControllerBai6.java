package com.example.baitapBuoi32.bai6.controller;


import com.example.baitapBuoi32.bai6.services.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greet6")
public class GreetingControllerBai6 {
   @Autowired
   public GreetingService greetingService;

   @GetMapping
    public String greet(String name) {
        return greetingService.sayHello(name);
    }
}
