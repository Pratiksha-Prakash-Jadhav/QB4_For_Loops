package series.pattern.com;

import java.util.Scanner;

public class PrintSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter number of element: ");
		int n=sc.nextInt();
		
		int element=1;
		System.out.println("Series: ");
		for(int i=0;i<n;i++)
		{
			element=element*2;
			System.out.print(element+(", "));
		}
		
	}

}
