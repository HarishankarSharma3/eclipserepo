package opps;

public class Student {
	int studentId;
	String studentName;
	String studentCity;
	
	public Student()
	{
		System.out.println("--Its creating object--non-p");
	}
	public Student(int st)
	{
		System.out.println("creating parametrized constructor :(int)");
	}
	
	public void study()
	{
		System.out.println(studentName  +"is Studying");
	}
     public void showFullDetails()
     {
    	 System.out.println("My name is" + studentName);
    	 System.out.println("My id is" + studentId);
    	 System.out.println("My city is" + studentCity);
     }



}
