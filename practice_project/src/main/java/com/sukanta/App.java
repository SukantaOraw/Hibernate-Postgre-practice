package com.sukanta;

// import java.util.Arrays;

import org.hibernate.Session;
// import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        System.out.println("Starting Session ...");

        // Build this only once
        Session session = new Configuration()
                .addAnnotatedClass(com.sukanta.Student.class)
                .addAnnotatedClass(com.sukanta.Laptop.class)
                .configure()
                .buildSessionFactory()
                .openSession();

        // 9.many-to-many mapping
        
        Transaction transaction = session.beginTransaction();

        // create laptop
        Laptop laptop1 = new Laptop();
        // laptop1.setLid(2);
        laptop1.setName("Asus");
        laptop1.setModel("Strix");
        laptop1.setRam(8);

        Laptop laptop2 = new Laptop();
        // laptop2.setLid(3);
        laptop2.setName("Lenevo");
        laptop2.setModel("Yoga 15");
        laptop2.setRam(32);

        Laptop laptop3 = new Laptop();
        // laptop3.setLid(4);
        laptop3.setName("HP");
        laptop3.setModel("Omen");
        laptop3.setRam(24);

        // create student
        Student student1 = new Student();
        // student1.setsId(12);
        student1.setsName("Arjun");
        student1.setsDept("CSE-AIML");

        Student student2 = new Student();
        // student2.setsId(19);
        student2.setsName("Prithwi");
        student2.setsDept("BBA");

        Student student3 = new Student();
        // student2.setsId(20);
        student3.setsName("Soumyadeep");
        student3.setsDept("BCA");

        // Here, adding the laptops to students and 
        // the students to laptops in one line using helpr functions
        student1.addLaptop(laptop1);
        student1.addLaptop(laptop2);
        student2.addLaptop(laptop2);
        student3.addLaptop(laptop3);

        // Save the laptop
        session.persist(laptop1);
        session.persist(laptop2);
        session.persist(laptop3);
        
        // save student
        session.persist(student1);
        session.persist(student2);
        session.persist(student3);

        transaction.commit();

        session.close();
    }
}
