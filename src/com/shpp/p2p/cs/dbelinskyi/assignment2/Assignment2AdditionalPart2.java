package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.console.TextProgram;

public class Assignment2AdditionalPart2 extends TextProgram {

    public void run(){
        int lastNumber = readInt("How much numbers is: ");

        for(int i = 0; i < lastNumber; i++){
            boolean dividedIntoThree = i % 3 == 0;
            boolean dividedIntoFive = i % 5 == 0;
            if (dividedIntoFive && dividedIntoThree){
                println("Buzz");
            } else if (dividedIntoThree) {
                println("Fizz");
            } else if (dividedIntoFive){
                println("Bazz");
            } else {
                println(i);
            }
        }
    }
}
