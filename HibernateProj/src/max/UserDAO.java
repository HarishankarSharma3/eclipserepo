package max;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

public class UserDAO {
	
	public void updateDetailById(int id)
	{
		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
        s.saveOrUpdate("userId", id);
	
		tx.commit();
		
	}

	public List<UserDto> viewByCriteria(int id) {

		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		Criteria cr = s.createCriteria(UserDto.class);
		cr.add(Restrictions.eq("userId", id));
		List<UserDto> list = cr.list();
		tx.commit();
		return list;
	}

	public List<UserDto> viewByCriteria() {

		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		Criteria cr = s.createCriteria(UserDto.class);
		List<UserDto> list = cr.list();
		tx.commit();
		return list;
	}

	public List<UserDto> viewById(int id) {

		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		Query q = s.createQuery("from UserDto where userId=:userId");
		q.setParameter("userId", id);
		List<UserDto> list = q.list();
		return list;
	}

	public List<UserDto> viewById() {

		Session s = SessionUtility.getSession();
		Transaction tx = s.beginTransaction();
		Query q = s.createQuery("from UserDto");
		List<UserDto> list = q.list();
		tx.commit();
		return list;
	}

	public boolean getVerfiyDetail(UserDto userDto) {
		try {
			Session s = SessionUtility.getSession();
			Transaction tx = s.beginTransaction();
			s.persist(userDto);

			tx.commit();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;

	}
	

}
