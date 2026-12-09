package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.console.TextProgram;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Assignment2Part1 extends TextProgram {

    public void run() {
        double[] equationParameters = readParameters(); //An array containing the equation parameters. Required for passing to another method
        findAndPrintTheRoots(equationParameters);
    }

    /**
     * Asks the user to enter three parameters for a quadratic equation
     *
     * @return array of three parameters of a quadratic equation; type double
     */
    public double[] readParameters() {
        double[] equationParameters = new double[3];

        equationParameters[0] = readDouble("Input number a: ");
        while (equationParameters[0] == 0) { //If the parameter A = 0, then it is not a quadratic equation
            println("Number A cannot be 0 in quadratic equation. Try another one;");
            equationParameters[0] = readDouble("Input number a: ");
        }
        equationParameters[1] = readDouble("Input number b: ");
        equationParameters[2] = readDouble("Input number c: ");

        return equationParameters;
    }

    /**
     * Finds and prints the roots of the equation in console
     *
     * @param equationParameters array of three parameters of a quadratic equation; type double
     */
    private void findAndPrintTheRoots(double[] equationParameters) {
        double discriminant = getDiscriminant(equationParameters);

        if (discriminant > 0) {
            println("There are two roots: " + findTheRoot(1, equationParameters, discriminant) +
                    " and " + findTheRoot(2, equationParameters, discriminant));
        } else if (discriminant == 0) {
            println("There is one root: " + findTheRoot(1, equationParameters, discriminant));

        } else if (discriminant < 0) {
            println("There are no real roots");
        } else { // In case the discriminant is NaN or infinity
            println("Incorrect numbers, please, try the others");
        }

    }

    /**
     * Calculates the discriminant.
     * Discriminant formula: (b * b) - (4 * a * c)
     *
     * @param equationParameters An array containing the parameters of a quadratic equation.
     *                           Index 0 - parameter A; index 1 - parameter B; index 2 - parameter C
     *                           Type double
     * @return                   The value of the discriminant, type double
     */
    private double getDiscriminant(double[] equationParameters) {
        double numA = equationParameters[0];
        double numB = equationParameters[1];
        double numC = equationParameters[2];

        return pow(numB, 2.0) - (4.0 * numA * numC);
    }

    /**
     * Finds one specific root of a quadratic equation
     * If it is the first root, the formula is (-B + √(D)) / (2 * A)
     * If it is the second root, the formula is (-B - √(D)) / (2 * A)
     *
     * @param numberOfRoot       The root number that determines which formula to apply. It can only have two values: 1 and 2. Type int
     * @param equationParameters An array containing the parameters of a quadratic equation.
     *                           Index 0 - parameter A; index 1 - parameter B; index 2 - parameter C
     *                           Type double
     * @param discriminant       Value of the discriminant, type double
     * @return                   The value of a specific root of a quadratic equation. Type double
     */
    private double findTheRoot(int numberOfRoot, double[] equationParameters, double discriminant) {
        double numA = equationParameters[0];
        double numB = equationParameters[1];

        if (numberOfRoot == 1) {
            return (-numB + sqrt(discriminant)) / (2 * numA);
        } else {
            return (-numB - sqrt(discriminant)) / (2 * numA);
        }
    }
}

