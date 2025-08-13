package com.in.irise;

import java.util.Scanner;

public class TableUserInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Number: ");
		int num=sc.nextInt();
		
		for(int i=1;i<=10;i++)
		{
			int table=i*num;
			System.out.println(table);
		}
		
		System.out.println("===========");
		System.out.println("Reverse of table");
		for(int b=10;b>=1;b--)
		{
			int revtable=b*num;
			System.out.println(revtable);
		}
	}

}
