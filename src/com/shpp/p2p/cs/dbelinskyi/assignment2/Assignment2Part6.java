package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.graphics.WindowProgram;
import acm.graphics.GOval;

import java.awt.*;

public class Assignment2Part6 extends WindowProgram {

    // Window width and height
    public static final int APPLICATION_WIDTH = 1200;
    public static final int APPLICATION_HEIGHT = 300;
    // Number of segments (rings) in the caterpillar
    private static final int NUMBER_OF_SEGMENTS = 10;
    // Segment size (diameter)
    private static final double DIAMETER_OF_SEGMENT = 70;
    // Margin from the edges along both axes
    private static final double MARGIN = 100;
    // Defining the border color of a segment and the color of the segment itself
    private static final Color COLOR_OF_BOUNDS = new Color(13, 142, 100);//todo naming Color?(done)
    private static final Color COLOR_OF_SEGMENT = new Color(0, 100, 0);

    /*
    Problem 6 - Caterpillar
    Use GOval to create a caterpillar
    The ovals must overlap each other in the correct order
    It is not necessary to center them or, for example, have them fill the entire space
    The color of each segment must be different from its edges.
    It must also be possible to change the number of segments (for example, via a constant)
    */
    public void run() {
        for (int i = 0; i < NUMBER_OF_SEGMENTS; i++) {
            drawSegment(getCoordinateX(i), getCoordinateY(i));
        }
    }

    /**
     * Draws a single segment at specific coordinates, with a specific size, and using specific colors
     * Prerequisite: The function is called with X and Y coordinates of type double
     * Result: The specified segment is drawn at the given coordinates
     */
    private void drawSegment(double coordinateX, double coordinateY) {
        GOval segment = new GOval(coordinateX, coordinateY, DIAMETER_OF_SEGMENT, DIAMETER_OF_SEGMENT);

        segment.setFilled(true);
        segment.setColor(COLOR_OF_BOUNDS);
        segment.setFillColor(COLOR_OF_SEGMENT);

        add(segment);
    }

    /**
     * Calculates the current X coordinate. We multiply half the segment's diameter by the segment index and add the margin from the edge
     * Prerequisite: An int-type segment index is provided as input
     * Result: A double-type X coordinate value is returned
     */
    private double getCoordinateX(int segmentIndex) {
        return MARGIN + ((DIAMETER_OF_SEGMENT / 2.0) * segmentIndex);
    }

    /**
     * Determines the current Y coordinate.
     * If the segment index is even, then the Y coordinate is half the segment length plus the offset from the edge
     * If it is odd, then the Y coordinate is simply the offset
     * Prerequisite: an int-type segment index is provided as input
     * Result: a double-type segment Y coordinate is provided as output
     */
    private double getCoordinateY(int segmentIndex) {
        if (segmentIndex % 2 == 0) {
            return MARGIN + (DIAMETER_OF_SEGMENT / 2.0);
        } else {
            return MARGIN;
        }
    }
}
