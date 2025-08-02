package max;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionUtility {
	private SessionUtility(){
		
	}
	private static SessionFactory sessionfactory;
	private static ThreadLocal<Session>safesession=new ThreadLocal<Session>();
	static{
		try {
			Configuration config = new Configuration();
			config.configure("/max/hibernate.cfg.xml");
			sessionfactory=config.buildSessionFactory();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
public static Session getSession(){
	Session session = safesession.get();
	if (session==null){
		session=sessionfactory.openSession();
		safesession.set(session);
	}
	return session;
}
public static void closeSession(){
	Session session = safesession.get();
	if(session!=null){
		safesession.set(null);
	}
	
}
}
