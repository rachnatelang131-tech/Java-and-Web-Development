package hqldemo;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;
import org.hibernate.query.Query;

public class HQLMain {

	  public static void main(String[] args) {
		  
		  Session s = new Configuration().buildSessionFactory().openSession();
	        Transaction t = s.beginTransaction();
	        
	        Query<Tester> q1 = s.createQuery("from Tester", Tester.class);
	        List<Tester> li = q1.list();
	        for(Tester t1 : li) {
	        	System.out.println(t1);
	        }
	        
	        Query q2 = s.createQuery("Select name from Tester where id = 111");
	        String name = (String) q2.uniqueResult();
	        	System.out.println(name);
	        	
	        	Query<Tester> q3 = s.createQuery("from Tester where salary > 40000");
		        List<Tester> li1 = q3.list();
		        for(Tester t2 : li1) {
		        	System.out.println(t2);
		        }
	      
	        
	        t.commit();
	        s.close();
	  	  
}
}
