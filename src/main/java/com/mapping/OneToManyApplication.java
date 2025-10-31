package com.mapping;

import com.mapping.oneToMany.Department;
import com.mapping.oneToMany.Employee;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OneToManyApplication {
    public static void main(String[] args) {

        SpringApplication.run(OneToManyApplication.class, args);

// 1️⃣ Configure Hibernate
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 2️⃣ CREATE - Save Department_1 & Employees
        Department dept = new Department();
        dept.setDeptName("IT Department_1");

        Employee e1 = new Employee("Ajay Kumar", 50000, dept);
        Employee e2 = new Employee("Rahul Sharma", 60000, dept);
        Employee e3 = new Employee("Sneha Reddy", 55000, dept);

        List<Employee> empList = Arrays.asList(e1, e2, e3);
        dept.setEmployees(empList);

        session.persist(dept);
        tx.commit();
        System.out.println("\n✅ Data Inserted Successfully!");

        // 3️⃣ READ - Fetch and Display
        session = factory.openSession();
        Department readDept = session.get(Department.class, dept.getId());
        if (readDept != null) {
            System.out.println("\n📄 Department_1: " + readDept.getDeptName());
            for (Employee emp : readDept.getEmployees()) {
                System.out.println(" - " + emp.getEmpName() + " | Salary: " + emp.getSalary());
            }
        }
        session.close();

        // 4️⃣ UPDATE - Modify data
        session = factory.openSession();
        tx = session.beginTransaction();

        Department updateDept = session.get(Department.class, dept.getId());
        if (updateDept != null) {
            updateDept.setDeptName("Software Department_1");
            updateDept.getEmployees().get(0).setSalary(70000);
            System.out.println("\n✏️ Department_1 Updated Successfully!");
        }

        tx.commit();
        session.close();

        // 5️⃣ DELETE - Remove department & employees
        /*session = factory.openSession();
        tx = session.beginTransaction();

        Department_1 deleteDept = session.get(Department_1.class, dept.getId());
        if (deleteDept != null) {
            session.remove(deleteDept);
            System.out.println("\n🗑 Department_1 Deleted Successfully!");
        }

        tx.commit();*/
        session.close();
        factory.close();

    }
}
