package fan.game.logic;

import java.util.Random;

public class SumExceedHundred {

	public static void main(String[] args) {
		Random random=new Random();
		int sum=0;
		
		for(;sum<=100;)
		{
			int num=random.nextInt(10)+1;
			sum=sum+num;
			System.out.println("Generate Current Sum is 100: "+sum);
			
		}
		System.out.println("Final Sum Exceed 100 is: "+sum);
	}
}
