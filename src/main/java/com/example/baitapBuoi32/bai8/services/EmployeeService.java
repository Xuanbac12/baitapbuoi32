package com.example.baitapBuoi32.bai8.services;



import com.example.baitapBuoi32.bai8.entity.Employee;
import com.example.baitapBuoi32.bai8.exception.EmployeeNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        // Mock data
        employees.add(new Employee(1, "Nguyen Van A", "Developer"));
        employees.add(new Employee(2, "Tran Thi B", "Tester"));
        employees.add(new Employee(3, "Le Van C", "Manager"));
    }

    public Employee getEmployeeById(int id) {
        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }
}