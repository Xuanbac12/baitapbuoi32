package com.example.baitapBuoi32.bai3.controller;

import com.example.baitapBuoi32.bai3.services.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    @GetMapping("/add")
    public int add(int a, int b){
        return calculatorService.add(a,b);
    }

    @GetMapping("/subtract")
    public int substract(int a, int b){
        return calculatorService.subtract(a,b);
    }

    @GetMapping("/multiply")
    public int multiply(int a, int b){
        return calculatorService.multiply(a,b);
    }

    @GetMapping("/divide")
    public double divide(double a, double b){
        return calculatorService.divide(a,b);
    }


}
