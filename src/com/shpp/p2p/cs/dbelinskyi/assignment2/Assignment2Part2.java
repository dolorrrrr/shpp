package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2Part2 extends WindowProgram {

    // Constants for adjusting the window size
    public static final int APPLICATION_WIDTH = 800;
    public static final int APPLICATION_HEIGHT = 800;

    //todo relevant values?(done)

    // Variable for determining the size of circles
    double diameter = getSmallerSide() / 3; //Diameter is 1/3 of smaller side

    /**
     * Problem 2 - Illusory Contours.
     * Create a white rectangle that overlaps four circles located at the corners of the window.
     * You should use constants to easily adjust the size of the circles, or calculate their size based on
     * the size of the window.
     * Solution:
     * 1. Create four black circles
     * 2. Create a square with its corners at the centers of the circles
     */
    public void run() {
        createCircles();
        createWhiteRectangle();
    }

    /**
     * Creates four circles at the corners of the window
     * Prerequisites: None; we only have a diameter constant and the window dimensions
     * Result: Four circles with the desired diameter are created at the corners of the window.
     */
    private void createCircles() {
        createFilledCircle(0.0, 0.0); // Верхнє ліве коло
        createFilledCircle((double) getWidth() - diameter, 0.0); // Верхнє праве коло//todo data types?(done)
        createFilledCircle(0.0, (double) getHeight() - diameter); // Нижнє ліве коло
        createFilledCircle((double) getWidth() - diameter, (double) getHeight() - diameter); // Нижнє праве коло
    }

    /**
     * Determines the smaller side of the window
     *
     * @return Size of the smaller side of the window
     */
    private double getSmallerSide() {
        return Math.min(getWidth(), getHeight());
    }

    /**
     * Creates a white rectangle with each corner located at the center of a circle
     * Prerequisite: Four circles have been created at the corners of the window
     * Result: A white rectangle is created that overlaps the existing circles
     */
    private void createWhiteRectangle() {
        double radius = diameter / 2.0; //The radius is half the diameter//todo magic number(disagree)

        GRect whiteRectangle = new GRect(radius, radius, (double) getWidth() - diameter, (double) getHeight() - diameter);

        whiteRectangle.setColor(Color.WHITE); // So that the edges are white, too
        whiteRectangle.setFillColor(Color.WHITE);
        whiteRectangle.setFilled(true);

        add(whiteRectangle);
    }

    /**
     * Creates a single filled black circle
     * Prerequisite: The circle's x and y coordinates are provided as input,
     * Result: A single filled black circle is created according to the specified parameters
     */
    private void createFilledCircle(double x, double y) {
        GOval circle = new GOval(x, y, diameter, diameter);
        circle.setFilled(true);
        add(circle);
    }

}
