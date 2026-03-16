package com.example.demo.jdbc.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

 private final EmployeeService service;

 public EmployeeController(EmployeeService service){
  this.service = service;
 }

 @PostMapping
 public Employee create(@RequestBody Employee emp){
  return service.save(emp);
 }

 @GetMapping("/jpa")
 public List<Employee> getJPA(){
  return service.getEmployeesJPA();
 }

 @GetMapping("/jdbc")
 public List<Employee> getJDBC(){
  return service.getEmployeesJDBC();
 }
 
}