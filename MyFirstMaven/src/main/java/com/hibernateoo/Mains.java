package com.hibernateoo;

import org.hibernate.*;
import org.hibernate.cfg.*;

public class Mains {

    public static void main(String[] args) {

        Students s1 = new Students(107, "Amit", "Pune", "amit@gmail.com", 85.5);
        Students s2 = new Students(108, "Rahul", "Mumbai", "rahul@gmail.com", 90.5);
        Students s3 = new Students(109, "Priya", "Delhi", "priya@gmail.com", 78.5);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Students.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session s = factory.openSession();

        Transaction t = s.beginTransaction();

        s.save(s1);
        s.save(s2);
        s.save(s3);

        t.commit();

        s.close();
        factory.close();

        System.out.println("Student Records Inserted Successfully!");
    }
}