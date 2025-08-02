package ioverriding;

public class Cl {
	public static void main(String[] args) {
		SBI sbi = new SBI();
		int inter = sbi.getInter();
		System.out.println(inter);
		Axis axix = new Axis();
		int inter2 = axix.getInter();
		System.out.println(inter2);
		
		Bank bank = new Bank();
		int inter3 = bank.getInter();
		System.out.println(inter3);
		Icci icci = new Icci();
		int inter4 = icci.getInter();
		System.out.println(inter4);
		
	}

}
