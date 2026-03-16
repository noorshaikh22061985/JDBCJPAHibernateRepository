package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.jdbc.EmployeeJdbcRepository;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

 private final EmployeeRepository jpaRepo;
 private final EmployeeJdbcRepository jdbcRepo;

 public EmployeeService(EmployeeRepository jpaRepo,
                        EmployeeJdbcRepository jdbcRepo){
  this.jpaRepo = jpaRepo;
  this.jdbcRepo = jdbcRepo;
 }

 public Employee save(Employee e){
  return jpaRepo.save(e);
 }

 public List<Employee> getEmployeesJPA(){
  return jpaRepo.findAll();
 }

 public List<Employee> getEmployeesJDBC(){
  return jdbcRepo.getEmployees();
 }
}