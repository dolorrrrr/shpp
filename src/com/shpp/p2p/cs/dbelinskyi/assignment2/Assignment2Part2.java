package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2Part2 extends WindowProgram {

    // Constants for adjusting the window size
    public static final int APPLICATION_WIDTH = 800;
    public static final int APPLICATION_HEIGHT = 800;

    /**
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
        createFilledCircle(0.0, 0.0); // Top left circle
        createFilledCircle((double) getWidth() - getDiameter(), 0.0); // Top right circle
        createFilledCircle(0.0, (double) getHeight() - getDiameter()); // Bottom left circle
        createFilledCircle((double) getWidth() - getDiameter(), (double) getHeight() - getDiameter()); // Bottom right circle
    }

    /**
     * Determines the diameter of the circles. The diameter is 1/3 of the shorter side.
     *
     * @return diameter of the circles. Type double
     */
    public double getDiameter() {
        return getSmallerSide() / 3.0;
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
        // The x- and y-coordinates of a square are the same and are the radius of the circle
        // (since the corners of the square lie at the centers of the circles).
        // The radius is half the diameter (diameter / 2)
        double coordinateXandY = getDiameter() / 2.0;

        GRect whiteRectangle = new GRect(coordinateXandY, coordinateXandY, (double) getWidth() - getDiameter(), (double) getHeight() - getDiameter());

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
        GOval circle = new GOval(x, y, getDiameter(), getDiameter());
        circle.setFilled(true);
        add(circle);
    }

}
