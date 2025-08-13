package com.in.irise;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Number: ");
		int num=sc.nextInt();
		
		int originalnum=num;
		int palindrome=0,num1,ramainder;
		for(;num!=0;num/=10)
		{
			ramainder=num%10;
			palindrome=palindrome*10+ramainder;
		}

       if(originalnum==palindrome)
       {
    	   System.out.println("It is Palindrome Number: "+originalnum);
       }
       else
       {
    	   System.out.println("It is Not Palindrome Number: "+originalnum);
       }
	}

}
