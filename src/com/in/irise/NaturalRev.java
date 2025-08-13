package com.in.irise;

import java.util.Scanner;

public class NaturalRev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Number: ");
		int n=sc.nextInt();
		
		for(int num=n;num>=0;num--)
		{
			System.out.println(num);
		}
	}

}
