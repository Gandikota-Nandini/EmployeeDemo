package com.example.EmployeeDemo;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employees")
public class Employee{

    @Id
    private int id;

    private String name;
    private String dept;
    private Double sal;
    private String date;

    public Employee() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
        
    }
    public Double getSalary() {
        return sal;
    }

   
    public void setSalary(Double sal) {
        this.sal = sal;
        
    }
    public String getDate() {
    	return date;
    }
    public void setDate(String date) {
    	this.date=date;
    }

}