package com.kodnest.Hibernet1;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;





/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the name, gender, salary");
       Employee emp = new Employee(sc.next(), sc.next(),sc.nextInt());
       
       Configuration con=new Configuration().configure("hibernate.cfg.xml");
//       con.addAnnotatedClass(Employee.class);
       SessionFactory factory = con.buildSessionFactory();
       
       Session session = factory.openSession();
       
       Transaction trasn=session.beginTransaction();
       
       session.save(emp);
       
       session.close();
       factory.close();
       
    }
}
