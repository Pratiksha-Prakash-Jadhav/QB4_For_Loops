package series.pattern.com;

import java.util.Scanner;

public class TribonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number: ");
		int num=sc.nextInt();
		int first=0,
		second=1, //Second value 1 or 0 you can use 
		third=1;
		
		
		System.out.println("Tribonacci Series: ");
		for(int i=1;i<=num;i++)
		{
			int tribonacci=first+second+third;
		
		
		first=second;
		second=third;
		third=tribonacci;
		
	System.out.println(tribonacci);
		}
	}

}
