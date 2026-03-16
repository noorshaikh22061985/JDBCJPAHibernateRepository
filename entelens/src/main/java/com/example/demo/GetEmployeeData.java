package com.example.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.example.demo.entity.Employee;

/**
 * @author ENTELENS
 * Hibernate Call
 */
public class GetEmployeeData {

 public static void main(String[] args) {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");
  cfg.addAnnotatedClass(Employee.class);

  SessionFactory factory = cfg.buildSessionFactory();
  Session session = factory.openSession();

  List<Employee> employees =
    session.createQuery("from Employee", Employee.class).list();

  for(Employee e : employees) {

   System.out.println(
     e.getId() + " | " +
     e.getName() + " | " +
     e.getDepartment()
   );

  }

  session.close();
  factory.close();

 }

}