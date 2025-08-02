package fact;

import java.util.Scanner;

public class F {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter factorial No:-");
		int nubr = sc.nextInt();
		int fact=1;
		  for(int i=1;i<=nubr;i++)
		  {
			  fact=fact*i;
		  }
		System.out.println("Factorial nubr is-");
		
	}

}
