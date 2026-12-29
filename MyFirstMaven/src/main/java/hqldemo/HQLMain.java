package hqldemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HQLMain {

    public static void main(String[] args) {

        Session s = new Configuration()
                .configure()
                .addAnnotatedClass(Tester.class)
                .buildSessionFactory()
                .openSession();

        Transaction t = s.beginTransaction();

        Query<Tester> q1 = s.createQuery("from Tester", Tester.class);
        List<Tester> li = q1.list();
        for (Tester t1 : li) {
            System.out.println(t1);
        }

        Query<String> q2 = s.createQuery("select name from Tester where id = 111", String.class);
        String name = q2.uniqueResult();
        System.out.println("Name: " + name);

        Query<Tester> q3 = s.createQuery("from Tester where salary > 40000", Tester.class);
        List<Tester> li1 = q3.list();
        for (Tester t2 : li1) {
            System.out.println(t2);
        }

        Query<Tester> q4 = s.createQuery("from Tester where id = :a", Tester.class);
        q4.setParameter("a", 105);
        List<Tester> li2 = q4.list();
        for (Tester t3 : li2) {
            System.out.println(t3);
        }

        Query<String> q5 = s.createQuery("select name from Tester", String.class);
        List<String> li3 = q5.list();
        for (String t4 : li3) {
            System.out.println(t4);
        }

        Query q6 = s.createQuery("update Tester set salary = 60000 where id = 111");
        int i = q6.executeUpdate();
        System.out.println("Records Updated: " + i);

        Query q7 = s.createQuery("delete from Tester where id = 111");
        int j = q7.executeUpdate();
        System.out.println("Records Deleted: " + j);
       
        Query<Long> q8 = s.createQuery("select count(*) from Tester", Long.class);
        Long count = q8.uniqueResult();
        System.out.println("Total Records: " + count);

        Query<Double> q9 = s.createQuery("select sum(salary) from Tester", Double.class);
        Double sum = q9.uniqueResult();
        System.out.println("Total Salary: " + sum);

        Query<Double> q10 = s.createQuery("select avg(salary) from Tester", Double.class);
        Double avg = q10.uniqueResult();
        System.out.println("Average Salary: " + avg);

        Query<Double> q11 = s.createQuery("select max(salary) from Tester", Double.class);
        Double max = q11.uniqueResult();
        System.out.println("Maximum Salary: " + max);

        Query<Double> q12 = s.createQuery("select min(salary) from Tester", Double.class);
        Double min = q12.uniqueResult();
        System.out.println("Minimum Salary: " + min);

        t.commit();
        s.close();
    }
}