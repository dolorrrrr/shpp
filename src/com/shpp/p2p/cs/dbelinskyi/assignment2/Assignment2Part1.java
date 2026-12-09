package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.console.TextProgram;

import static java.lang.Math.*;

public class Assignment2Part1 extends TextProgram {
    /*
    We have three input numbers — the coefficients of a quadratic equation.//todo this is method description, not about "we"
    The quadratic equation is of the form a * (x^2) + b*x + c = 0.
    Solution:
    1. We receive three numbers from the user.
    2. We find the discriminant using the formula b^2 - 4ac.//todo what is 4ac?
    3. We consider three cases:
    3.1 The discriminant is greater than 0—two roots; the formula is -b ± √(D)/ 2a //todo this is no valid formula
    3.2 If the discriminant is zero—one root; formula: -b / 2a //todo what is 2a?
    3.3 If the discriminant is less than zero—no roots; formula: sqrt(-1) / 0 (just kidding — there’s no formula)//todo why "/0"?
    4. Derive the result
     */
    public void run() {
        double userNumberA = readDouble("Input number a: ");
        double userNumberB = readDouble("Input number b: ");
        double userNumberC = readDouble("Input number c: ");

        printAnswer(userNumberA, userNumberB, userNumberC);

        //todo why inout in run, but print in apart method?
    }

    /**
     * Calculates the discriminant, solves the equation, and prints the result
     * Prerequisite: Three double-precision numbers are provided as input—the coefficients of the equation
     * Result: The solution to the quadratic equation is printed to the console
     */
    //todo what does the method printAnswer do? Naming, responsibility?
    private void printAnswer(double numA, double numB, double numC) {
        double discriminant = getDiscriminant(numA, numB, numC);

        if (discriminant > 0) {
            double root1 = ((-numB) + sqrt(discriminant)) / (2 * numA);
            double root2 = ((-numB) - sqrt(discriminant)) / (2 * numA);
            println("There are two roots: " + root1 + " and " + root2);
        } else if (discriminant == 0) {
            double root1 = (-numB) / (2 * numA);
            println("There is one root: " + (root1));

        } else if (discriminant < 0) {
            println("There is no real roots");//todo "...are roots..."
        } else { // In case the discriminant is NaN or infinity
            println("Incorrect numbers, please, try the others");
        }

    }

    /**
     * Takes three coefficients of a quadratic equation and calculates the discriminant.
     * Discriminant formula: b^2 - 4ac
     * Prerequisite: The function takes three double-precision numbers as input—the coefficients of the quadratic equation
     * Result: The function returns the discriminant as a double-precision number
     */
    private double getDiscriminant(double numA, double numB, double numC) {
        double discriminant = pow(numB, 2) - (4 * numA * numC);
        println("Discriminant = " + discriminant);//todo method responsibility?  necessary?
        return discriminant;
    }
}
/*
0 0 0
0 0 1
0 1 0
1 0 0
1 1 0
1 0 1
0 1 1

1 2 1



*/

