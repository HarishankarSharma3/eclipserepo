package max;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

public class ParentsDAO {

	public List<Father> getDetailByHQL(int fid) {
		Session s = SessionUtility.getSesssionn();
		Transaction tx = s.beginTransaction();
		// Criteria cr = s.createCriteria(Father.class);
		Query cr = s.createQuery("from Father where fid=:fid");
		cr.setParameter("fid", fid);
		List<Father> list = cr.list();

		tx.commit();
		return list;
	}

	public List<Father> getDetail() {
		Session s = SessionUtility.getSesssionn();
		Transaction tx = s.beginTransaction();
		// Criteria cr = s.createCriteria(Father.class);
		Query cr = s.createQuery("from Father");
		List<Father> list = cr.list();

		tx.commit();
		return list;
	}

	public List<Father> getDetail(int fid) {
		Session s = SessionUtility.getSesssionn();
		Transaction tx = s.beginTransaction();
		Criteria cr = s.createCriteria(Father.class);
		cr.add(Restrictions.eq("fid", fid));
		List<Father> list = cr.list();
		tx.commit();
		return list;
	}

	public boolean insertData(Father f) {
		Session s = SessionUtility.getSesssionn();
		Transaction tx = s.beginTransaction();
		Integer t = (Integer) s.save(f);

		tx.commit();
		if (t > 0)
			return true;
		else
			return false;
	}
}
