package max;

import java.util.Scanner;

public class F {
	public static void main(String[] args) {
		int fact=1;
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the fact number");
		   int n=sc.nextInt();
		     for(int i=n;i>=1;i--)
		     {
		      fact=fact*i;
		     }
		 System.out.println(fact);

		}

	}

