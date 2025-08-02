package com.max.hibernateWithMavenProject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmDemo {
public static void main(String[] args) {
	
	Configuration cfg = new Configuration();
	cfg.configure("hibernate.cfg.xml");
	SessionFactory factory = cfg.buildSessionFactory();
	
	 Student student1= new Student();
	 student1.setId(5126262);
	 student1.setName("Sugreev");
	 student1.setCity("patna");
	 student1.setQulification("MCA");
	 
	 Certificate certificate = new Certificate();
	 certificate.setCourse("pathon");
	 certificate.setDuration("1.5 month");
	 student1.setCerti(certificate);
	
	 
	 Student student2= new Student();
	 student2.setId(5500);
	 student2.setName("pawan");
	 student2.setCity("Delhi");
	 student2.setQulification("BCA");
	 
	 Certificate certificate1 = new Certificate();
	 certificate1.setCourse("java");
	 certificate1.setDuration("3 smonth");
	 student2.setCerti(certificate1);
	 
	 
	 Student student3= new Student();
	 student3.setId(22262);
	 student3.setName("raju");
	 student3.setCity("lko");
	 student3.setQulification("CA");
	 
	 Certificate certificate2 = new Certificate();
	 certificate2.setCourse("php");
	 certificate2.setDuration("5 month");
	 student3.setCerti(certificate2);
	 
	 Session s=factory.openSession();
	Transaction tx = s.beginTransaction();
	
	//objects save
	
	s.save(student1);
	s.save(student2);
	
	
	
	 tx.commit();
	 s.close();
	 factory.close();
}
	
	
}
