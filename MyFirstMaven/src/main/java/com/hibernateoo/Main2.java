package com.hibernateoo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Configuration cfg = new Configuration();
        cfg.configure();
        
        cfg.addAnnotatedClass(User.class);

        SessionFactory sf = cfg.buildSessionFactory();

        Session s = sf.openSession();

        Transaction t = s.beginTransaction();

        for (int i = 1; i <= 5; i++) {
            User u = new User();
            System.out.println("Enter User ID:");
            u.setId(sc.nextInt());
            System.out.println("Enter User Name:");
            u.setName(sc.next());
            System.out.println("Enter Email:");
            u.setEmail(sc.next());
            System.out.println("Enter Password:");
            u.setPassword(sc.next());
            s.save(u);
            System.out.println("User " + i + " added successfully!");
        }

        t.commit();

        s.close();
        sf.close();
        sc.close();

        System.out.println("All 5 Users inserted successfully!");

    }
}