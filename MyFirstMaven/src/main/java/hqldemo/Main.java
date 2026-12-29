package hqldemo;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        Tester t1 = new Tester();

        t1.setId(117);
        t1.setName("Rachnaa");
        t1.setAddress("Pune");
        t1.setSalary(56002.78);

        Tester t2 = new Tester();

        t2.setId(118);
        t2.setName("Rohan");
        t2.setAddress("Delhi");
        t2.setSalary(73000.123);

        Session s = new Configuration()
                .configure()
                .addAnnotatedClass(Tester.class)
                .buildSessionFactory()
                .openSession();

        Transaction t = s.beginTransaction();

        s.save(t1);
        s.save(t2);

        t.commit();

        s.close();
    }
}