package fact;

import java.util.Scanner;

public class FactorialIterative {
	
	   public static void main(String []args){
	     Scanner sc=new Scanner(System.in);
	     int number=sc.nextInt();
	     System.out.println("Enter Factorial Number :-");
	     int act = 1 ;
	        for(int i=1;i<=number;i++)
	{

	act=act*i; 
	 
	}
	        System.out.println(act);
	}

	}

