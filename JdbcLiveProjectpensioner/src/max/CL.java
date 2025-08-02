package max;

import java.util.Scanner;

public class CL {
public static void main(String[] args) {
	
	Scanner s = new Scanner(System.in);
	System.out.println("Enter Your Name");
	String n = s.nextLine();
	System.out.println("DOB- YYYY/MM/DD");
	String dob = s.nextLine();
	System.out.println("Type");
	String t = s.nextLine();
	System.out.println("Gender");
	String g = s.nextLine();
	Pensioner p=new Pensioner();
	p.setDob(dob);
	p.setGndr(g);
	p.setName(n);
	p.setType(t);
	PensionerBO pensionerBO=new PensionerBO();
	pensionerBO.getPensionerDetail(p);
	
}
}
