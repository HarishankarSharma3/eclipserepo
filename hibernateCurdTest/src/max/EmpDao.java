package max;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class EmpDao {

	//insert
	 public boolean insertData(EmpBean empBean) {
	        Session session = null;
	        Transaction tx = null;
	        try {
	            session = SessionUtility.getSession();
	            tx = session.beginTransaction();
	            session.persist(empBean);
	            
	            tx.commit();
	            return true;
	        } catch (Exception e) {
	            if (tx != null) {
	                tx.rollback();
	            }
	            e.printStackTrace();
	            return false;
	        } finally {
	            if (session != null) {
	                session.close();
	            }
	        }
	    }

	 //update
	 public boolean updateEmp(EmpBean empBean){
		 try {
			 Session session = SessionUtility.getSession();
			 Transaction tx = session.beginTransaction();
			session.saveOrUpdate(empBean);
			tx.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
		 
		return false;
		}
		 
		 //View
	 public List<EmpBean> viewByCriteria() {

			Session s = SessionUtility.getSession();
			Transaction tx = s.beginTransaction();
			Criteria cr = s.createCriteria(EmpBean.class);
			List<EmpBean> list = cr.list();
			tx.commit();
			return list;
		}

}