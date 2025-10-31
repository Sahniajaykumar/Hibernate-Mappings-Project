package com.mapping.manyToOne;

import jakarta.persistence.*;

@Entity
@Table(name = "departmentManyToOne")
public class Department_1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String deptName;

    public Department_1() {}

    public Department_1(String deptName) {
        this.deptName = deptName;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }

    @Override
    public String toString() {
        return "Department_1{" +
                "id=" + id +
                ", deptName='" + deptName + '\'' +
                '}';
    }
}
