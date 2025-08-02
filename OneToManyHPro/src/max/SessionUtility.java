package max;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.classic.Session;

public class SessionUtility {
	private static SessionFactory sf;
	private static ThreadLocal<Session> sess=new ThreadLocal<Session>();
	static
	{
		try {
			Configuration conf = new Configuration();
			conf.configure("/max/hibernate.cfg.xml");
			 sf = conf.buildSessionFactory();
			
		 } catch (Exception e) {
			e.printStackTrace();
		 
          }

	}
	
	public static Session getSesssionn()
	{
		Session s=sess.get();
		  if(s==null)
		  {
			 s=sf.openSession(); 
			  sess.set(s);
		  }
		return s;
	}
	public static void closession()
	{
		Session s=sess.get();
		 if(s!=null)
		 {
			 sess.set(null);
		 }
	}
	
}
