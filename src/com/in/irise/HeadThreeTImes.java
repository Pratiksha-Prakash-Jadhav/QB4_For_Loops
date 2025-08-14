package com.in.irise;

import java.util.Random;

public class HeadThreeTImes {

	public static void main(String[] args) {
       
		Random rand = new Random();
        int headsCount = 0;
        int totalFlips = 0;

        for ( ; headsCount < 3; ) {
            totalFlips++;
            String flip = rand.nextBoolean() ? "Heads" : "Tails";
            System.out.println("Flip " + totalFlips + ": " + flip);

            if (flip.equals("Heads")) {
                headsCount++;
            }
        }

        System.out.println(" Got 3 Heads after " + totalFlips + " flips!");
	}

}
