package max;

public class CASAB {
public static void main(String[] args) {
	CTax cTax=new KTax();
	String tax = cTax.tax(50000);
	System.out.println(tax);
}
}
