package com.mapping;

import com.mapping.manyToOne.Department_1;
import com.mapping.manyToOne.Employee_1;
import org.springframework.boot.SpringApplication;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
@SpringBootApplication
public class ManyToOneApplication {
    public static void main(String[] args) {

        SpringApplication.run(OneToManyApplication.class, args);

        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 1️⃣ CREATE (Save)
        Department_1 dept = new Department_1("IT");
        session.save(dept);

        Employee_1 emp1 = new Employee_1("Ajay Kumar", "Developer", dept);
        Employee_1 emp2 = new Employee_1("Rahul Sharma", "Tester", dept);

        session.save(emp1);
        session.save(emp2);

        // 2️⃣ READ (Fetch)
        System.out.println("\n--- All Employees ---");
        List<Employee_1> employee1s = session.createQuery("from Employee_1", Employee_1.class).list();
        for (Employee_1 e : employee1s) {
            System.out.println(e.getEmpName() + " - " + e.getDepartment().getDeptName());
        }

        // 3️⃣ UPDATE
        Employee_1 e1 = session.get(Employee_1.class, 1);
        if (e1 != null) {
            e1.setPosition("Senior Developer");
            session.update(e1);
            System.out.println("\nUpdated Employee_1: " + e1.getEmpName());
        }

        // 4️⃣ DELETE
        /*Employee_1 e2 = session.get(Employee_1.class, 2);
        if (e2 != null) {
            session.delete(e2);
            System.out.println("\nDeleted Employee_1: " + e2.getEmpName());
        }
*/
        tx.commit();
        session.close();
        factory.close();

        System.out.println("\n✅ CRUD operations completed successfully!");

    }
}
