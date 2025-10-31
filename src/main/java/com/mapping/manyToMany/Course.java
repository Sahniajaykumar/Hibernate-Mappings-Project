package com.mapping.manyToMany;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courseManyToMany")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String courseName;

    @ManyToMany(mappedBy = "courses")  // mapped by courses in Student class
    private Set<Student_M> students = new HashSet<>();

    public Course() {}

    public Course(String courseName) {
        this.courseName = courseName;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Set<Student_M> getStudents() { return students; }
    public void setStudents(Set<Student_M> students) { this.students = students; }

}
