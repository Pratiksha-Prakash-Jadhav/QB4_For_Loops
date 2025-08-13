package com.in.irise;

import java.util.Scanner;

public class naturalone_to_n {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num=sc.nextInt();
		
		for(int n=1;n<=num;n++)
		{
			System.out.println(n);
		}
	}

}
