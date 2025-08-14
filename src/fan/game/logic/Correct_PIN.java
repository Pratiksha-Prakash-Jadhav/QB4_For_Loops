package fan.game.logic;

import java.util.Scanner;

public class Correct_PIN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		int correctPIN=1234;
		int enterPIN=0;
		
		for(;enterPIN!=correctPIN;)
		{
			System.out.println("Enter your correct PIN: ");
			 enterPIN=sc.nextInt();
			 if(enterPIN!=correctPIN)
			 {
				 System.out.println("incorrect PIN.try Again");
			 }
		}
		System.out.println("Access Granted");
	}

}
