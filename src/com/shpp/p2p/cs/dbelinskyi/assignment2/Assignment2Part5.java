package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

public class Assignment2Part5 extends WindowProgram {

    //todo Screen size?(done)
    public static final int APPLICATION_WIDTH = 600;
    public static final int APPLICATION_HEIGHT = 600;

    /* The number of rows and columns in the grid, respectively. */
    private static final int NUM_ROWS = 8;
    private static final int NUM_COLS = 7;

    /* The width and height of each box. */
    private static final double BOX_SIZE = 40;

    /* The horizontal and vertical spacing between the boxes. */
    private static final double BOX_SPACING = 20;

    public void run() {
        //Determine the width and height of the entire matrix
        //Formula: number (columns/rows * cell size) + (number of spaces * space length)
        double matrixWidth = (NUM_COLS * BOX_SIZE) + ((NUM_COLS - 1) * BOX_SPACING);
        double matrixHeight = (NUM_ROWS * BOX_SIZE) + ((NUM_ROWS - 1) * BOX_SPACING);

        drawCells(getStartCoordinateX(matrixWidth), getStartCoordinateY(matrixHeight), matrixHeight);
    }

    /**
     * Creates a matrix of squares
     * Prerequisite: The starting coordinates for the matrix, its total length, and width have been specified
     * Result: A centered matrix has been created; the program has finished
     */
    private void drawCells(double coordinateX, double coordinateY, double matrixHeight) {
        for (int i = 0; i < NUM_COLS; i++) {
            drawCellColumn(coordinateX, coordinateY);
            coordinateY = getStartCoordinateY(matrixHeight);  // The Y coordinate must be reset to its initial value
            coordinateX += BOX_SIZE + BOX_SPACING; // Move to the next column along the X-axis
        }
    }

    /**
     * Determines the initial X coordinate for the matrix
     * Formula: half the screen width minus half the matrix width
     * Prerequisite: The input is the width of a matrix of type double
     * Result: The output is the initial X coordinate of type double
     */
    private double getStartCoordinateX(double matrixWidth) {
        return (getWidth() / 2.0) - (matrixWidth / 2.0);
    }

    /**
     * Determines the initial X coordinate for the matrix
     * Formula: half the screen width minus half the matrix width
     * Prerequisite: the matrix width is provided as input
     * Result: Returns the initial X coordinate as a double
     */
    private double getStartCoordinateY(double matrixHeight) {
        return (getHeight() / 2.0) - (matrixHeight / 2.0);
    }

    /**
     * Creates a single column of squares in a matrix
     * Prerequisite: The X and Y coordinates (of type double) from which the column should be constructed are provided as input
     * Result: One column is created; afterward, the Y coordinate must be reset to its initial value
     */
    private void drawCellColumn(double coordinateX, double coordinateY) {
        for (int j = 0; j < NUM_ROWS; j++) {
            createCell(coordinateX, coordinateY);
            coordinateY += BOX_SIZE + BOX_SPACING;
        }
    }

    /**
     * Creates a single filled square in a matrix
     * Prerequisite: The X and Y coordinates (of type double) at which the square should be located are provided as input
     * Result: A filled square is created in the matrix
     */
    private void createCell(double coordinateX, double coordinateY) {
        GRect cell = new GRect(coordinateX, coordinateY, BOX_SIZE, BOX_SIZE);
        cell.setFilled(true);
        add(cell);
    }
}


