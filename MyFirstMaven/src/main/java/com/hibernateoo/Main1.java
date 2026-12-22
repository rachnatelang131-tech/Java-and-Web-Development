package com.hibernateoo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main1 {

    public static void main(String[] args) {

        Manager m = new Manager();

        m.setId(110);
        m.setName("Rachna");
        m.setDept("Entc");
        m.setSalary(500000);

        Manager m1 = new Manager();

        m1.setId(111);
        m1.setName("Ram");
        m1.setDept("Entc");
        m1.setSalary(560000);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Manager.class);
        
        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        try {

            session.save(m);
            session.save(m1);

            tx.commit();

            System.out.println("Data inserted successfully!");

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();
            factory.close();

        }
    }
}