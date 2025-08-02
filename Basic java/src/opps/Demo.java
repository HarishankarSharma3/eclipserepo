package opps;

public class Demo {
	public static void main(String[] args) {
		Student st1 = new Student();
		st1.studentName="Shankar";
		st1.studentId= 4;
		st1.studentCity= "Noida";
		st1.study();
		st1.showFullDetails();
		System.out.println("-----Second details---");
		Student st2 = new Student(12);
		st2.studentName="shyam"; 
		st2.studentId= 8;
		st2.studentCity= "Delhi";
		st2.study();
		st2.showFullDetails();
		
	}

}
