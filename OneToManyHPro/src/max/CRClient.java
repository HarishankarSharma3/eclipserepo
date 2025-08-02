package max;

import java.util.List;

public class CRClient {
	public static void main(String[] args) {
		ParentsDAO p=new ParentsDAO();
		  List<Father> list = p.getDetail();
		  for( Father t:list)
		  {
			  System.out.println("-----FATHER DETAILS------");
			  System.out.println(t.getFid()+ " "+t.getFname()+" "+t.getAdd());
			  
			    List<Child> clist = t.getClist();
			      System.out.println("-----CHILD DETAILS-------");
			      for(Child q:clist)
			      {
			    	  System.out.println(q.getCid()+" "+q.getCname()+" "+q.getGndr());
			      }
		  }
	}

}
