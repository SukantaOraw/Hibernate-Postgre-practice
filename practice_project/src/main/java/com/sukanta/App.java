package com.sukanta;

import java.util.Arrays;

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

        // 7.One-to-many mapping
        
        Transaction transaction = session.beginTransaction();

        // create laptop
        Laptop laptop1 = new Laptop();
        laptop1.setLid(2);
        laptop1.setName("Asus");
        laptop1.setModel("Strix");
        laptop1.setRam(8);

        Laptop laptop2 = new Laptop();
        laptop2.setLid(3);
        laptop2.setName("Dell");
        laptop2.setModel("G15");
        laptop2.setRam(32);

        // create student
        Student student = new Student();
        student.setsId(25);
        student.setsName("Atanu");
        student.setsDept("CSE-AIML");

        // assign laptop
        student.setLaptops(Arrays.asList(laptop1, laptop2));
        
        // IMPORTANT
        laptop1.setStudent(student);
        laptop2.setStudent(student);

        // Save the laptop
        session.persist(laptop1);
        // Save the laptop
        session.persist(laptop2);
        // save student
        session.persist(student);

        transaction.commit();

        // Fetch data form the two tables using the foreign key concept
        Student joinStudent = new Student();
        joinStudent = session.find(Student.class, 25);

        System.out.println(joinStudent.toString());
        // Output
        // Student [sId=25, sName=Atanu, sDept=CSE-AIML, laptop=[Laptop [lid=2,
        // name=Asus, model=Strix, ram=8], Laptop [lid=3, name=Dell, model=G15,
        // ram=32]]]

        session.close();
    }
}
