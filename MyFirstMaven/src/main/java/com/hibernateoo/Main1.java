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
        cfg.configure();

        cfg.addAnnotatedClass(Manager.class);

        SessionFactory sf = cfg.buildSessionFactory();

        Session s = sf.openSession();

        Transaction t = s.beginTransaction();

        s.saveOrUpdate(m);
        s.saveOrUpdate(m1);
        s.update(m);
        s.update(m1);
        // s.delete(m1);
        
        Manager mm = s.get(Manager.class, 110);
        System.out.println(mm);
        
        Manager mm1 = s.get(Manager.class, 111);
        System.out.println(mm1);

        t.commit();

        s.close();
        sf.close();

        System.out.println("Data saved successfully!");

    }
}