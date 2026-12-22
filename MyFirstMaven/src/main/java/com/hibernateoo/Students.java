package com.hibernateoo;

import javax.persistence.*;

@Entity
public class Students {

    @Id
    int rollNo;

    String name;
    String city;
    String email;
    double marks;

    public Students(int rollNo, String name, String city, String email, double marks) {
        super();
        this.rollNo = rollNo;
        this.name = name;
        this.city = city;
        this.email = email;
        this.marks = marks;
    }
}