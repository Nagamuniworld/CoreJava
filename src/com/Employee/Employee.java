package com.Employee;

public class Employee {
   private int id;
   private String name;
   private double salary;
   private boolean active;
   
   public static void main(String[] args) {
	   Employee emp= new Employee();
	   emp.name="Nagamuni";
	   emp.salary=100000.30;
	   emp.active=true;
	   
	   System.out.println(emp.name +" " + emp.salary +" "+ emp.active);
   }
}
