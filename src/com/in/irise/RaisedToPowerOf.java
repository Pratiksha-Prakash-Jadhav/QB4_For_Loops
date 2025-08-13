package com.in.irise;

import java.util.Scanner;

public class RaisedToPowerOf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your base value: ");
		double base=sc.nextDouble();
		
		System.out.println("Enter your exponent value: ");
		double exponent=sc.nextDouble();
		
		double result=Math.pow(base, exponent);
		
		System.out.println(base +"raised  to the power of "+exponent+"is: "+result);
	}

}
