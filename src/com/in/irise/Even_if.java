package com.in.irise;

public class Even_if {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Print all 1 to 100 even number: ");
		
		for(int i=1;i<=100;i++)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
		}
		
		System.out.println("print all 1 to 100 even number without using if condition: ");
		
		for(int j=100;j>=1;j=j-2)
		{
			
			System.out.println(j);
		}
		
		System.out.println("print all number 1 to 100 odd number: ");
		for(int k=1;k<=100;k++)
		{
			if(k%2!=0) {
				System.out.println(k);
			}
		}
		
		System.out.println("Print all number 1 to 100 odd number without using if condition: ");
		for(int m=1;m<=100;m=m+2)
		{
			System.out.println(m);
		}
	}

}
