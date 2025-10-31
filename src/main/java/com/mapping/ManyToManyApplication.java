package com.mapping;

import com.mapping.manyToMany.Course;
import com.mapping.manyToMany.Student_M;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;
public class ManyToManyApplication {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 1️⃣ Create Courses
        Course course1 = new Course("Java");
        Course course2 = new Course("Spring Boot");
        Course course3 = new Course("ReactJS");

        // 2️⃣ Create Students
        Student_M student1 = new Student_M("Ajay Kumar");
        Student_M student2 = new Student_M("Rahul Sharma");

        // 3️⃣ Set Relationships
        student1.getCourses().add(course1);
        student1.getCourses().add(course2);

        student2.getCourses().add(course2);
        student2.getCourses().add(course3);

        // 4️⃣ Save
        session.save(student1);
        session.save(student2);

        tx.commit();

        // 5️⃣ Fetch Students
        List<Student_M> students = session.createQuery("from Student_M", Student_M.class).list();
        System.out.println("\n--- Student-Course List ---");
        for (Student_M s : students) {
            System.out.println(s.getStudentName() + " enrolled in:");
            s.getCourses().forEach(c -> System.out.println(" - " + c.getCourseName()));
        }

        session.close();
        factory.close();

        System.out.println("\n✅ Many-to-Many Mapping Completed Successfully!");
    }
}

