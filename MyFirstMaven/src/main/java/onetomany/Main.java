package onetomany;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        User u = new User();

        u.setUid(101);
        u.setUname("rachna");
        u.setAddress("pune");

        Vehicle V1 = new Vehicle();

        V1.setVid(102);
        V1.setVname("Honda");
        V1.setColour("Black");

        Vehicle V2 = new Vehicle();

        V2.setVid(103);
        V2.setVname("Activa");
        V2.setColour("White");

        u.getLi().add(V1);
        u.getLi().add(V2);

        V1.setU(u);
        V2.setU(u);

        Configuration cfg = new Configuration()
                .configure()
                .addAnnotatedClass(Vehicle.class)
                .addAnnotatedClass(User.class);

        Session s = cfg.buildSessionFactory().openSession();

        Transaction t = s.beginTransaction();

        s.save(u);
        s.save(V1);
        s.save(V2);

        t.commit();

        s.close();

    }
}