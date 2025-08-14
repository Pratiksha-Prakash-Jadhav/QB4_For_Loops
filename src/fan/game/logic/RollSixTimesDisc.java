package fan.game.logic;

import java.util.Random;

public class RollSixTimesDisc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random rand = new Random();
        int roll;

        
        for ( ; ; ) {
            roll = rand.nextInt(6) + 1; 
            System.out.println("Rolled: " + roll);

            if (roll == 6) {
                System.out.println("You rolled a 6! Stopping...");
                break; 
            }
        }
	}

}
