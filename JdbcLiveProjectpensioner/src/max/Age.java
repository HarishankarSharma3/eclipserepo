package max;

import java.time.LocalDate;
import java.time.Period;

public class Age {
	 public static int  getAge(int yyyy,int mm, int dd) {
	        LocalDate birthdate = LocalDate.of(yyyy,mm,dd);
	        LocalDate currentDate = LocalDate.now();
	        int age = calculateAge(birthdate, currentDate);
	       return age;
	    }

	    private static int calculateAge(LocalDate birthdate, LocalDate currentDate) {
	        Period period = Period.between(birthdate, currentDate);
	        
	          return period.getYears();
	 
}
	    
	   public static String getCurDate()
	   {
		   LocalDate myObj = LocalDate.now(); 
		   return myObj.toString();
	   }
}
