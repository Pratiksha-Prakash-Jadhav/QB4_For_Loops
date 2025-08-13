package com.in.irise;

import java.util.Scanner;

public class ReverseDigit {

	 public static void main(String[] args) {
		
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter Digit: ");
		 int digit=sc.nextInt();
		 
		 int rev=0,s;
		 for(int i=digit;i>0;)
		 {
			s=i%10;
			rev=rev*10+s;
			i=i/10;
			 
		 }
		 System.out.println("Reverse of Digit : "+rev);
	}
}
