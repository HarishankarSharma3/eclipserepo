package max;

public class PensionerBO {
public void getPensionerDetail(Pensioner p)
{
	PensionerDTO pdto=new PensionerDTO();
	String g = p.getGndr();
	 String n = p.getName();
	  String t = p.getType();
	String d = p.getDob();
	   String[] age = d.split("/");
	    int yyyy= Integer.parseInt(age[0]);
	    int mm= Integer.parseInt(age[1]);
	    int dd= Integer.parseInt(age[2]);
	   int cage = Age.getAge(yyyy,mm,dd);
	      
	    	  if(t.equalsIgnoreCase("OldAge")  && cage>=60)
	    	  {
	    		  pdto.setAmount(600);
	    	  }
	    	  else if(t.equalsIgnoreCase("widow") && cage>=40)
	    	  {
	    		  pdto.setAmount(500);
	    	  }
	    	  else if(t.equalsIgnoreCase("disability") && cage >=20)
	    	  {
	    		  pdto.setAmount(400);
	    	  }
	    	  pdto.setAge(cage);
	    	  pdto.setDob(d);
	    	  pdto.setGndr(g);
	    	  pdto.setName(n);
	    	  pdto.setStatus("Done");
	    	  pdto.setType(t);
	    	  pdto.setCdate(Age.getCurDate());
	      
	 
	      PensionerDAO pensionerDAO=new PensionerDAO();
	      pensionerDAO.getPenData(pdto);
}

}
