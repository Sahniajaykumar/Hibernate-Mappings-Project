package com.mapping;

import com.mapping.oneToOne.Address;
import com.mapping.oneToOne.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


@SpringBootApplication
public class OneToOneApplication {

	public static void main(String[] args) {

		SpringApplication.run(OneToOneApplication.class, args);

		// Step 1: Create Configuration
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml"); // loads from resources

		// Step 2: Build SessionFactory
		SessionFactory factory = config.buildSessionFactory();

		// Step 3: Open Session
		Session session = factory.openSession();

		// Step 4: Begin Transaction
		Transaction tx = session.beginTransaction();

		// Step 5: Create Objects
		Address address = new Address("Bangalore", "Karnataka", "560076");
		Student student = new Student("Ajay Kumar", "Java Full Stack");

		student.setAddress(address);

		// Step 6: Save the data
		session.persist(student);  // Cascade saves address too

		// Step 7: Commit Transaction
		tx.commit();

		// 🔹 READ (FETCH)
		System.out.println("\n📄 Fetching Student and Address:");
		Student fetchedStudent = session.get(Student.class, student.getId());
		if (fetchedStudent != null) {
			System.out.println("Student Name: " + fetchedStudent.getName());
			System.out.println("Course: " + fetchedStudent.getCourse());
			Address addr = fetchedStudent.getAddress();
			System.out.println("Address: " + addr.getCity() + ", " + addr.getState() + " - " + addr.getPinCode());
		}

		// 🔹 UPDATE
		Transaction tx2 = session.beginTransaction();
		Student updateStudent = session.get(Student.class, student.getId());
		if (updateStudent != null) {
			updateStudent.setCourse("Spring Boot Development");
			updateStudent.getAddress().setCity("Hyderabad");
			session.update(updateStudent);
			System.out.println("\n✏️ Student and Address updated successfully!");
		}
		tx2.commit();

		// 🔹 DELETE
		Transaction tx3 = session.beginTransaction();
		Student deleteStudent = session.get(Student.class, student.getId());
		if (deleteStudent != null) {
			session.delete(deleteStudent); // Cascade deletes address too
			System.out.println("\n🗑 Student and Address deleted successfully!");
		}
		tx3.commit();

		// Step 8: Close Session & Factory
		session.close();
		factory.close();

		System.out.println("✅ One-to-One mapping saved successfully!");

	}
}

