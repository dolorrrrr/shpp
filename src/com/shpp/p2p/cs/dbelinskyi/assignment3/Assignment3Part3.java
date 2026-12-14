package com.shpp.p2p.cs.dbelinskyi.assignment3;

import com.shpp.cs.a.console.TextProgram;

public class Assignment3Part3 extends TextProgram {

    private static final double BASE = 8.0;
    private static final int EXPONENT = 10;

    public void run() {
        println(raiseToPower(BASE, EXPONENT));
    }

    private double raiseToPower(double base, int exponent) {//todo є проблема з тим, що числа можуть бути NaN чи Infinity, тому ідея з else це від'ємне число  - погана
        if (exponent > 0) {
            double startBase = base;
            for (int i = 1; i < exponent; i++){
                base *= startBase;
            }
            return base;
        } else if (exponent == 0) {
            return 1;
        } else {
            double startBase = base;
            for (int i = -1; i > exponent; i--){
                base *= startBase;
            }
            base = 1 / base;
            return base; //todo що якщо якесь значення буде більше... чекаай, а дабл же має більший діапазон ніж інт
        }
    }
}
