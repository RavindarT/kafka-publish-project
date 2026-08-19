package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/getEmployees")
    public ResponseEntity getEmployee() {
        try{
        System.out.println(     employeeService.getEmployees() );

        } catch(Exception e){
            e.printStackTrace();
        }
        return ResponseEntity.ok("test");
    }
}
