package com.kodnest.firsthibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("enter name, email, mobile number, account number, password, amount");
    	Bank_User bs = new Bank_User(sc.next(), sc.next(), sc.next(), sc.nextInt(), sc.next(), sc.nextInt());
    	
    	// step 1
    	Configuration conf = new Configuration().configure("hibernate.cfg.xml");
    	
    	// step 2
    	SessionFactory factory = conf.buildSessionFactory();
    	
    	// step 3
    	Session session = factory.openSession();
    	
    	// step 4
    	Transaction transaction =  session.beginTransaction();
    	
    	// step 5
    	
    	session.persist(bs);
    	
    	// step 6
    	
    	transaction.commit();
    	
    	// step 7
    	session.close();
    	factory.close();
    	sc.close();
    }
}
