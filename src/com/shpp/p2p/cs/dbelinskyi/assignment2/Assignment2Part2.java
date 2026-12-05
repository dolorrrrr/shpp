package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2Part2 extends WindowProgram{

    // Constants for adjusting the window size
    public static final int APPLICATION_WIDTH = 800;
    public static final int APPLICATION_HEIGHT = 800;

    // Constant for adjusting the ball size
    public static final int DIAMETER = 300;

    /**
     * Problem 2 - Illusory Contours.
     * Create a white rectangle that overlaps four circles located at the corners of the window.
     * You should use constants to easily adjust the size of the circles, or calculate their size based on
     * the size of the window.
     * Solution:
     * 1. Create four black circles
     * 2. Create a square with its corners at the centers of the circles
     */
    public void run(){
        createCircles();
        createWhiteRectangle();
    }

    /**
     * Creates four circles at the corners of the window
     * Prerequisites: None; we only have a diameter constant and the window dimensions
     * Result: Four circles with the desired diameter are created at the corners of the window.
     */
    private void createCircles(){
        createFilledCircle(0, 0, DIAMETER, DIAMETER); // Верхнє ліве коло
        createFilledCircle(getWidth() - DIAMETER, 0, DIAMETER, DIAMETER); // Верхнє праве коло
        createFilledCircle(0, getHeight() - DIAMETER, DIAMETER, DIAMETER); // Нижнє ліве коло
        createFilledCircle(getWidth() - DIAMETER, getHeight() - DIAMETER, DIAMETER, DIAMETER); // Нижнє праве коло
    }

    /**
     * Creates a white rectangle with each corner located at the center of a circle
     * Prerequisite: Four circles have been created at the corners of the window
     * Result: A white rectangle is created that overlaps the existing circles
     */
    private void createWhiteRectangle(){
        double radius = DIAMETER / 2.0; //The radius is half the diameter

        GRect whiteRectangle = new GRect(radius, radius, getWidth() - DIAMETER, getHeight() - DIAMETER);

        whiteRectangle.setColor(Color.WHITE); // So that the edges are white, too
        whiteRectangle.setFillColor(Color.WHITE);
        whiteRectangle.setFilled(true);

        add(whiteRectangle);
    }

    /**
     * Creates a single filled black circle
     * Prerequisite: The circle's x and y coordinates are provided as input, along with its height and width
     * Result: A single filled black circle is created according to the specified parameters
     */
    private void createFilledCircle(double x, double y, double w, double h){
        GOval circle  = new GOval(x , y, w, h);
        circle.setFilled(true);
        add(circle);
    }

}
