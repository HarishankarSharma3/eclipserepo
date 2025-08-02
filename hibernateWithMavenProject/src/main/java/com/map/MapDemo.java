package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MapDemo {
   public static void main(String[] args) {
	
	Configuration cfg = new Configuration();
	cfg.configure("hibernate.cfg.xml");
	SessionFactory factory = cfg.buildSessionFactory();
   
	// Creating first question and answer
	Question qu1 = new Question();
	qu1.setQuestionId(226);
	qu1.setQuestion("What is Java?");
	
	Answer ans1 = new Answer();
	ans1.setAnswerId(484655);
	ans1.setAnswer("Java is a programming language.");
	ans1.setQuestion(qu1);;
	qu1.setAnswer(ans1);  // Correctly setting answer to question 1

	// Creating second question and answer
	Question qu2 = new Question();
	qu2.setQuestionId(555);
	qu2.setQuestion("What is Collection Framework?");
	
	Answer ans2 = new Answer();
	ans2.setAnswerId(5621410);
	ans2.setAnswer("API to work with a group of objects.");
	ans2.setQuestion(qu2);
	qu2.setAnswer(ans2);  // Correctly setting answer to question 2

	// Opening session
	Session s = factory.openSession();
    Transaction tx = s.beginTransaction();
    
    // Saving objects
    s.save(ans1);
    s.save(qu1);
    s.save(ans2);
    s.save(qu2);

    //fech data
    Question newQ = (Question)s.get(Question.class, 555);
    System.out.println(newQ.getQuestion());
    System.out.println(newQ.getAnswer().getAnswer());
    
    tx.commit();
	s.close();
	factory.close();
   }
}