package com.mapping.manyToOne;

import jakarta.persistence.*;

@Entity
@Table(name = "employeeManyToOne")
public class Employee_1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String empName;
    private String position;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department_1 department1;

    public Employee_1() {}

    public Employee_1(String empName, String position, Department_1 department1) {
        this.empName = empName;
        this.position = position;
        this.department1 = department1;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Department_1 getDepartment() { return department1; }
    public void setDepartment(Department_1 department1) { this.department1 = department1; }

    @Override
    public String toString() {
        return "Employee_1{" +
                "id=" + id +
                ", empName='" + empName + '\'' +
                ", position='" + position + '\'' +
                ", department1=" + department1 +
                '}';
    }
}
