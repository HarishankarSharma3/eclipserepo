package max;


import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import org.hibernate.criterion.Restrictions;



public class EmpDAO {
	
	public  List<EmpDto> viewByCriteria(int id)
	{
		Session s =  SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		Criteria cr = s.createCriteria(EmpDto.class);
		 cr.add(Restrictions.eq("eid", id));
		 List<EmpDto> list= cr.list();
		 tx.commit();
		 return list;
	}
	public List<EmpDto> viewByCriteria()
	{
		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		Criteria cr = s.createCriteria(EmpDto.class);
		 
		 List<EmpDto> list= cr.list();
		 
		 tx.commit();
		 return list;
	}
	
	
	
	
	
	public  List<EmpDto> viewByID(int id)
	{
		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		 Query q = s.createQuery("from EmpDto where eid=:eid");
		  q.setParameter("eid", id);
		 List<EmpDto> list= q.list();
		 tx.commit();
		 return list;
	}
	public List<EmpDto> viewByID()
	{
		Session s =  SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		 Query q = s.createQuery("from EmpDto");
		 List<EmpDto> list= q.list();
		 tx.commit();
		 return list;
	}
	
	
	
public boolean getVerifyDetail(EmpDto empDto)
{
	try {
		
		Session s =  SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		 s.persist(empDto);
		 tx.commit();
		 return true;
	} catch (Exception e) {
		e.printStackTrace();
	} 
	return false;
}
}
