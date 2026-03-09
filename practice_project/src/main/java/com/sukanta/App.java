package com.sukanta;

import org.hibernate.Session;
// import org.hibernate.SessionFactory;
// import org.hibernate.Transaction;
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

        // 1.For data writing to db
        // Student s1 = new Student();
        // s1.setsId(407);
        // s1.setsName("Bapi");
        // s1.setsDept("BBA");

        // Transaction transaction = session.beginTransaction();
        // session.persist(s1);
        // transaction.commit();

        // 2.For fetching data
        // Student s2 = new Student();
        // s2 = session.find(Student.class, 42);
        // System.out.println(s2.getsName());

        // 3.Update data
        // Transaction transaction = session.beginTransaction();
        // Student s3 = new Student();
        // s3 = session.find(Student.class, 407);
        // s3.setsDept("CSE");
        // session.merge(s3);
        // transaction.commit();

        // 4.Delete data
        // Transaction transaction = session.beginTransaction();
        // Student s3 = new Student();
        // s3 = session.find(Student.class, 407);
        // session.remove(s3);
        // transaction.commit();

        // Transaction transaction = session.beginTransaction();

        // // create laptop
        // Laptop laptop = new Laptop();
        // laptop.setLid(1);
        // laptop.setName("Lenovo");
        // laptop.setModel("ThinkPad T14");
        // laptop.setRam(16);

        // // save laptop
        // session.persist(laptop);

        // // create student
        // Student student = new Student();
        // student.setsId(101);
        // student.setsName("Sukanta");
        // student.setsDept("CSE");

        // // assign laptop
        // student.setLaptop(laptop);

        // // save student
        // session.persist(student);

        // transaction.commit();

        session.close();
    }
}
