
package com.hibernateoo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        // Creating Employee objects
    	Employee e1 = new Employee(104, "Ram", "Pune", "r@gmail.com", 45000);
    	Employee e2 = new Employee(105, "Ramesh", "Mumbai", "ramesh@gmail.com", 5000);
    	Employee e3 = new Employee(106, "Ramu", "Delhi", "ra@gmail.com", 15000);
        // Creating Configuration
        Configuration cfg = new Configuration();

        cfg.configure("hibernate.cfg.xml");

        cfg.addAnnotatedClass(Employee.class);

        //SessionFactory
        SessionFactory factory = cfg.buildSessionFactory();
        //Opening Session
        Session s = factory.openSession();
        //Starting Transaction
        Transaction t = s.beginTransaction();
        //Saving Employee objects
        s.save(e1);
        s.save(e2);
        s.save(e3);

        // Committing Transaction
        t.commit();

        // Closing Session and Factory
        s.close();
        factory.close();

        System.out.println("Done");
    }
}
