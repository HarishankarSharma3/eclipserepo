package max;

import java.util.List;

public class ViewCl {

 public static void main(String[] args) {
	 EmpDAo empDao = new EmpDAo();
	 List<EmpBean> lst = empDao.view();
	 
	 for( EmpBean p:lst)
		 {
		 System.out.println(p.getId()+ "---" +p.getName()+ "---" +p.getAdd());
		 }
}
}
