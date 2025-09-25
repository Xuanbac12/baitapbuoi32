package com.example.baitapBuoi32.bai2.services;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String sayHello(String name){
        return "Hello " +name  +"!";
    }
}
