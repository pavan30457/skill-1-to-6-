package klu.Hibernate_crud;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import jakarta.transaction.Transaction;

/**
 * Hello world! 
 */
public class App { 
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Configuration config = new Configuration();
        		config.configure("hibernate.cfg.xml");
        		
        		SessionFactory factory = config.buildSessionFactory();
        		
        		Session session =  factory.openSession();
        		
        		Transaction tx = session.beginTransaction();
        		
        		//code
        		/*Write HQL queries to retrieve all products sorted by fn: 
        			a. Ascending order 
        			b. Descending order */
        		
        		String hqlasc = "FROM  Employee e ORDERBY BY e.fn ASC";
        		List<Employee> empasc = session.createQuery(hqlasc,Employee.class).list();
        		for(Employee emp : empasc)
        		{
        			System.out.println(emp.getId()+" "+emp.getFn()+" "+emp.getLn()+" "+emp.getSal());
        		}
        		System.out.println("\n");
        		//descending order
        		String hqldesc = "FROM  Employee e ORDERBY BY e.fn ASC";
        		List<Employee> empdesc= session.createQuery(hqldesc,Employee.class).list();
        		for(Employee emp : empdesc)
        		{
        			System.out.println(emp.getId()+" "+emp.getFn()+" "+emp.getLn()+" "+emp.getSal());
        		}
        		session.close();
    }
}
