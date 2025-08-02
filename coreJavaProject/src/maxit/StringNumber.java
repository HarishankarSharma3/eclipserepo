package maxit;

import java.util.Scanner;

public class StringNumber {

public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter Reverse Number:");
	int num = sc.nextInt();

	int rev=0;
	
	while(num !=0)
	{
		int remendr=num%10;
		rev=rev*10+remendr;
		num=num/10;
	}
	System.out.println("This is Reverse Number:-"+ rev);
	
}
}
