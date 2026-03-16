package com.example.demo.jdbc;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Employee;

@Repository
public class EmployeeJdbcRepository {

 private final JdbcTemplate jdbcTemplate;

 public EmployeeJdbcRepository(JdbcTemplate jdbcTemplate){
  this.jdbcTemplate = jdbcTemplate;
 }

 public List<Employee> getEmployees(){

  String sql = "SELECT id,name,department FROM employee";

  return jdbcTemplate.query(sql,(rs,rowNum)->{

   Employee e = new Employee();
   e.setName(rs.getString("name"));
   e.setDepartment(rs.getString("department"));

   return e;

  });
 }

}