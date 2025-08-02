package com.max.hibernateWithMavenProject;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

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
    public static void main( String[] args ) throws IOException
    {	
    	
    	
    	System.out.println("Project started.....");
	Configuration cfg = new Configuration();
	cfg.configure("hibernate.cfg.xml");

	SessionFactory factory = cfg.buildSessionFactory();
	// creating object of Student
	Student st = new Student();
	st.setId(47);
	st.setName("harry");
	st.setCity("delhi");
	st.setQulification("CA");
	System.out.println(st);

	// creating object of Address
Address ad = new Address();
	ad.setStreet("street8");
	ad.setCity("mumbai");
	ad.setAddedDate(new Date());
	ad.setX(585.25565);
	ad.setOpen(true);
	//
// reading image

FileInputStream fis = new FileInputStream("src/main/java/pic.jpg");
byte[] data = new byte[fis.available()];
	fis.read(data);
    ad.setImage(data);

	Session session = factory.openSession();
	Transaction tx = session.beginTransaction();
	session.save(st);
	session.save(ad);
	tx.commit();
	session.close();
	
	System.out.println("-----Done-----");

}}
