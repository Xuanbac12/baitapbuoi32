package com.example.baitapBuoi32.bai5.controller;

import com.example.baitapBuoi32.bai4.entity.Product;
import com.example.baitapBuoi32.bai5.entity.Students;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentsController {

    @PostMapping
    public ResponseEntity<Students> add(@RequestBody Students students){
       return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Students> getStudentById(
            @PathVariable int id,
            @RequestParam String fullName,
            @RequestParam String maSoSV) {

        Students student = new Students();
        student.setId(id);
        student.setFullName(fullName);
        student.setMaSoSV(maSoSV);

        return ResponseEntity.ok(student);
    }


}
