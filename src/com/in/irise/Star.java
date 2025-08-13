package com.in.irise;

public class Star {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Vertical Star: ");
		for(int i=1;i<=10;i++)
		{
			//vertical stars
			System.out.println("*");
		}
		
		System.out.println("Horizental Star: ");
		for(int j=1;j<10;j++)
		{
			System.out.print("*");
		}
		
		System.out.println("\n Vertical Star with one space: ");
		for(int i=1;i<=10;i++)
		{
			//vertical stars
			System.out.println("*\n");
		}
		
		System.out.println("Horizental Star with one space: ");
		for(int j=1;j<10;j++)
		{
			System.out.print("* ");
		}
	}

}
