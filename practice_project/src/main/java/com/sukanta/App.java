package com.sukanta;

import org.hibernate.Session;
// import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Starting Session ...");

        // Configuration cfg = new Configuration();
        // cfg.addAnnotatedClass(com.sukanta.Student.class);
        // cfg.configure();

        // SessionFactory sf = cfg.buildSessionFactory();
        // Session session = sf.openSession();

        // Build this only once
        Session session = new Configuration()
                .addAnnotatedClass(com.sukanta.Student.class)
                .addAnnotatedClass(com.sukanta.Laptop.class)
                .configure()
                .buildSessionFactory()
                .openSession();

        // 5.One-to-one mapping
        
        Transaction transaction = session.beginTransaction();

        // create laptop
        Laptop laptop = new Laptop();
        laptop.setLid(1);
        laptop.setName("Lenovo");
        laptop.setModel("ThinkPad T14");
        laptop.setRam(16);

        // save laptop
        session.persist(laptop);

        // create student
        Student student = new Student();
        student.setsId(54);
        student.setsName("Arindam");
        student.setsDept("CSE");

        // assign laptop
        student.setLaptop(laptop);

        // save student
        session.persist(student);

        transaction.commit();

        // 6.Fetch data form two tables using the foreign key concept

        Student joinStudent = new Student();
        joinStudent = session.find(Student.class, 54);

        System.out.println(joinStudent.toString());
        // Output
        // Student [sId=54, sName=Arindam, sDept=CSE, laptop=Laptop [lid=1, name=Lenovo, model=ThinkPad T14, ram=16]]

        session.close();
    }
}
