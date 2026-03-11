package com.kluef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class App {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml"); // Hibernate configuration file
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Insert multiple records
        Department d1 = new Department("IT", "Handles IT operations", new Date(), "Active");
        Department d2 = new Department("HR", "Handles recruitment and employee relations", new Date(), "Active");
        Department d3 = new Department("Finance", "Manages budgets and accounts", new Date(), "Inactive");
        Department d4 = new Department("Finance", "Manages budgets and accounts", new Date(), "Inactive");

        session.persist(d1);
        session.persist(d2);
        session.persist(d3);
        session.persist(d4);

        tx.commit();
        System.out.println("Inserted Departments with IDs: " + d1.getId() + ", " + d2.getId() + ", " + d3.getId()+ d4.getId() + ", ");

        // Delete one record (example: delete HR department)
        Transaction tx2 = session.beginTransaction();
        Department deptToDelete = session.get(Department.class, d2.getId());
        if (deptToDelete != null) {
            session.remove(deptToDelete);
            System.out.println("Deleted Department with ID: " + d2.getId());
        } else {
            System.out.println("Department not found!");
        }
        tx2.commit();

        session.close();
        factory.close();
    }
}