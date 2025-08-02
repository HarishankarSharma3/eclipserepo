package max.view;

import java.util.List;

import max.EmpBean;
import max.EmpDao;

public class ViewCl {
	public static void main(String[] args) {
		EmpDao empDao = new EmpDao();
		 List<EmpBean> lis = empDao.viewByCriteria();
		 for( EmpBean p:lis){
			 System.out.println(p.getId()+"-"+p.getName()+"-"+p.getPhone()+"-"+p.getAdd()+"-"+p.getEducation()+"-"+p.getEmailId()+"-"+p.getPassword());
		 }
		 
		
		
	}

}
