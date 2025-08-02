package maxit;

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your String:");
		String s = sc.nextLine();
		char ch;
		String r="";
		
		for(int i=0;i<s.length();i++)
		{
			ch=s.charAt(i);
			r=ch+r;
		}
		System.out.println("This is a reverse String:---" + r);
		
		
		
	}
		}
	
	



