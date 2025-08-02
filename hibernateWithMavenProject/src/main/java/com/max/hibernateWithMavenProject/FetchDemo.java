package com.max.hibernateWithMavenProject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchDemo {
	public static void main(String[] args) {
		// get ,load
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory facrory = cfg.buildSessionFactory();
		Session session = facrory.openSession();

	try {
		Student student = (Student) session.get(Student.class, 47);
		System.out.println(student.getName()+" : "+student.getCity()+" : "+student.getQulification()+" : "+student.getId());
		Address add = (Address) session.get(Address.class, 2);
		System.out.println(add.getStreet()+" "+add.getCity());
		session.close();
		facrory.close();
		
	} catch (Exception e) {
		e.printStackTrace();
	}

	}

}
