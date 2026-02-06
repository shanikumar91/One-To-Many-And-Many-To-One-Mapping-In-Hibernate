package com.radhey.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.radhey.config.HibernateConfig;
import com.radhey.entity.Address;
import com.radhey.entity.Employee;

public class Main {
	public static void main(String[] args) {
		System.out.println("hare krishna");
		
		Employee emp = new Employee();
		emp.setName("Mohan");
		emp.setGender("male");
		emp.setCountry("India");
		emp.setSalary(200000);
		
		Address add = new Address();
		add.setCity("Chandigard");
		add.setState("UP");
		add.setEmployee(emp);
		
		Address add1 = new Address();
		add1.setCity("Bhagpat");
		add1.setState("UP");
		add1.setEmployee(emp);
		
		Address add2 = new Address();
		add2.setCity("Gurugram");
		add2.setState("UP");
		add2.setEmployee(emp);
		
		Address add3 = new Address();
		add3.setCity("Sharanpur");
		add3.setState("UP");
		add3.setEmployee(emp);
		
		List<Address> list = new ArrayList<Address>();
		list.add(add);
		list.add(add1);
		list.add(add2);
		list.add(add3);
		emp.setAddresses(list);
		
		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
//		Save data in the database
		session.persist(emp);
		session.persist(add);
		session.persist(add1);
		session.persist(add2);
		session.persist(add3);

		transaction.commit();
		

		

		session.close();
		System.out.println("hare Ram");
	}

}
