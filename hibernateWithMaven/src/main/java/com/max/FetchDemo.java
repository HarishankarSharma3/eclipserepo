package com.max;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchDemo {
	public static void main(String[] args) {
		//get ,load
		Configuration cfg = new Configuration();
		cfg.configure();
		SessionFactory facrory = cfg.buildSessionFactory();
		Session session = facrory.openSession();
		
		Student student = (Student)session.get(Student.class, 1); 
		System.out.println(student);
		
		
		session.close();
		
		
	}

}
