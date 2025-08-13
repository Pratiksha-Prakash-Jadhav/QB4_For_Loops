package com.in.irise;

import java.util.Scanner;

public class SumAllNatural {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		int sum=0;
		System.out.println("Enter number: ");
		int n=sc.nextInt();
		
		for(int i=1;i<=n;++i)
		{		
			sum+=i;
		}
        
		System.out.println("Sum of all natural number: "+sum);
		System.out.println("==========");
//		
//		System.out.println("\n Enter a number: ");
//		int num=sc.nextInt();
		int sum1=0;
		
		for(int j=1;j<=n;++j)
		{
			if(j%2==0)
			{
				sum1+=j;
			}
		}
		System.out.println("Sum of all even number: "+sum1);
		System.out.println("=================");
//		System.out.println("\n Enter a Number: ");
//		int n1=sc.nextInt();
		int sum2=0;
		for(int k=1;k<=n;++k)
		{
			if(k%2!=0)
			{
//				System.out.println(k);
				sum2+=k;
			}
		}
		System.out.println("Sum of all odd number: "+sum2);
		
	}

}
