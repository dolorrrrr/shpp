package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.console.TextProgram;

public class Assignment2AdditionalPart2 extends TextProgram {

    /**
     * Bonus Task 2: Fizz Bazz Buzz
     * This is a game in which players take turns saying numbers (including zero).
     * If a number is divisible by 3, say “Fizz.”
     * If the number is divisible by 5, say “Bazz”
     * If the number is divisible by both 3 and 5, say “Buzz”
     * The program should ask the user up to what number everyone should count
     * Solution:
     * 1. Ask the user for a number
     * 2. Count off all the numbers
     */
    public void run() {
        int lastNumber = readInt("Until what number will the game run: ");

        for (int i = 0; i < lastNumber; i++) {
            sayAnswer(i);
        }
    }

    /**
     * Displays the correct answer—a number, or “Fizz,” “Bazz,” or “Buzz”
     *
     * @param currentNumber The current number, type int
     */
    private void sayAnswer(int currentNumber) {
        boolean isDividedIntoThree = currentNumber % 3 == 0;
        boolean isDividedIntoFive = currentNumber % 5 == 0;

        //First, we need to check if the number is divisible by both 3 and 5
        //Otherwise, we'll get the wrong answer
        if (isDividedIntoFive && isDividedIntoThree) {
            println("Buzz");
        } else if (isDividedIntoThree) {
            println("Fizz");
        } else if (isDividedIntoFive) {
            println("Bazz");
        } else {
            println(currentNumber);
        }
    }
}
