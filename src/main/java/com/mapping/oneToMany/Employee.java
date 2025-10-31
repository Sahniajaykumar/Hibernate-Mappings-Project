package com.mapping.oneToMany;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String empName;
    private double salary;

    // Many employees belong to one department
    @ManyToOne
    @JoinColumn(name = "dept_id") // foreign key
    private Department department;

    public Employee() {}

    public Employee(String empName, double salary, Department department) {
        this.empName = empName;
        this.salary = salary;
        this.department = department;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    @Override
    public String toString() {
        return "Employee_1 [id=" + id + ", empName=" + empName + ", salary=" + salary + "]";
    }
}
