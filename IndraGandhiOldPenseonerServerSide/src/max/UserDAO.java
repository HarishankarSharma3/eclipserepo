package max;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

public class UserDAO {
	// insert data
	public boolean insertData(ClientDTO cdto) {
		try {
			Session session = SessionUtility.getSession();
			//session.persist(user);
			session.saveOrUpdate(cdto);
			Transaction transaction = session.beginTransaction();
			transaction.commit();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	//list down to  view all using Criteria
	public List<ClientDTO> viewByCriteria() {
		Session session = SessionUtility.getSession();
		Transaction transaction = session.beginTransaction();
		Criteria criteria = session.createCriteria(ClientDTO.class);
		// imposed Ascending order name
		// criteria.addOrder(Order.asc("name"));

		// imposed descending order name
		// criteria.addOrder(Order.desc("name"));

		// imposed some restriction on name.
		// criteria.add(Restrictions.ilike("name", "%John%"));

		transaction.commit();
		List<ClientDTO> list = criteria.list();
		return list;
	}

	// view single object using criteria
	public ClientDTO viewByCriteria(String adhar) {
		Session session = SessionUtility.getSession();
		Transaction transction = session.beginTransaction();
		Criteria criteria = session.createCriteria(ClientDTO.class);
		criteria.add(Restrictions.eq("uid", adhar));
		transction.commit();
		List<ClientDTO> list = criteria.list();
		ClientDTO cdto = list.get(0);
		return cdto;
	}
	
	//delete
	public void deleteDetails(String adhar) {
		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		ClientDTO u=(ClientDTO)s.get(ClientDTO.class, adhar);
		s.delete(u);
		tx.commit();

	
	}
	
	
	
	
	
}
