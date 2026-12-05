package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GLabel;
import com.shpp.cs.a.graphics.WindowProgram;
import acm.graphics.GRect;

import java.awt.*;

public class Assignment2Part4 extends WindowProgram {

    //Set the width and height of the window
    public static final int APPLICATION_WIDTH = 600;
    public static final int APPLICATION_HEIGHT = 600;

    //Set the width and height of the flag
    private static final double FLAG_WIDTH = 500;
    private static final double FLAG_HEIGHT = 350;

    //Determines the number of colors
    private static final double NUMBER_OF_COLORS = 3;

    //Sets the font and size of the text
    private static final String FONT = "Roboto-35";

    //Color constants to be used in the flag
    private static final Color FIRST_COLOR = new Color(0, 255, 247);
    private static final Color SECOND_COLOR = new Color(36, 145, 142);
    private static final Color THIRD_COLOR = new Color(65, 128, 126);

    //Specifies the name of the country that will be used as the caption for the flag in the “Flag of ...” format
    private static final String COUNTRY = "Nowhereland";

    /**
     * Task 4 - Flags
     * You need to create a centered flag consisting of three vertical colors
     * The flag's dimensions are controlled by constants
     * In addition, you need to create a caption indicating what the flag represents (Flag of ...)
     * First, we create the flag:
     *  1. We create a centered `flagBackground`; this is necessary to center the entire flag
     *  2. We create the colors themselves, which are tied specifically to the `flagBackground`.
     * After that, we create the label; the only challenge here is positioning it correctly.
     * The label’s position depends on the window’s dimensions. So first, I simply create the text, and then
     * I set its position using the setLocation() method provided by GLabel.
     */
    public void run() {
        createFlag();
        createNameOfCountry();
    }

    /**
     * Creates a centered, filled flag
     * Prerequisites: None
     * Result: A flag is created and positioned in the center of the window
     */
    private void createFlag() {
        //Set the coordinates for the flag so that it is centered on the screen
        //Subtract half the width/height of the flag from half the width/height of the screen
        double flagCoordinateX = (getWidth() / 2.0) - (FLAG_WIDTH / 2.0);
        double flagCoordinateY = (getHeight() / 2.0) - (FLAG_HEIGHT / 2.0);

        //Creating a flag shape, which is needed to correctly position the filled-in sections within it
        GRect flagBackground = new GRect(flagCoordinateX, flagCoordinateY, FLAG_WIDTH, FLAG_HEIGHT);
        add(flagBackground);

        //We call the makePartOfFlag method as many times as there are colors in the flag (even though the condition clearly specifies only
        // three colors, I designed it so that the number is adjustable)
        for (int i = 0; i < NUMBER_OF_COLORS; i++) {
            makePartOfFlag(i, flagBackground);
        }

        add(flagBackground); //I think it'll look better with a border. And just in case one of the colors is white
    }

    /**
     * Create a flag caption located at the bottom right of the window
     * Prerequisites: None
     * Result: A flag caption has been created and is located at the bottom right of the screen
     */
    private void createNameOfCountry() {
        //First, we simply create the text and its font, and only then do we set its position
        GLabel nameOfCountry = new GLabel("Flag of " + COUNTRY);
        nameOfCountry.setFont(FONT);
        //X coordinate = window width - text width
        //Y coordinate = window height - BOTTOM text width
        nameOfCountry.setLocation(getWidth() - nameOfCountry.getWidth(), getHeight() - nameOfCountry.getDescent());
        add(nameOfCountry);
    }

    /**
     * Creates a single, finished section of the flag.
     * Prerequisite: An `int` value representing the section number and a previously created `GRect` flag shape are provided as input.
     * Result: A finished, filled-in section of the flag is created.
     */
    private void makePartOfFlag(int numberOfPart, GRect flag) {
        //We determine the width of each section of the flag and the X-coordinate for each section, since they are different each time
        double widthOfFlagPart = FLAG_WIDTH / NUMBER_OF_COLORS;
        double coordinateXForFlagPart = flag.getX() + (widthOfFlagPart * numberOfPart);

        // Creating a section of the flag
        GRect flagPart = new GRect(coordinateXForFlagPart, flag.getY(), widthOfFlagPart, FLAG_HEIGHT);
        flagPart.setFilled(true);
        setColorOfFlagPart(numberOfPart, flagPart); //Since the colors also vary depending on the flag number, this method colors each part of the flag separately

        add(flagPart);
    }

    /**
     * Specifies the color used to fill a portion of the flag
     * Prerequisite: An int-type portion number and a created flag portion shape are provided as input
     * Result: The portion of the flag is filled with the specified colors
     */
    private void setColorOfFlagPart(int numberOfPart, GRect flagPart) {
        //Numbering starts at 0; the appropriate color is selected based on the section of the flag
        switch (numberOfPart) {
            case (0):
                flagPart.setColor(FIRST_COLOR);
                flagPart.setFillColor(FIRST_COLOR);
                break;
            case (1):
                flagPart.setColor(SECOND_COLOR);
                flagPart.setFillColor(SECOND_COLOR);
                break;
            case (2):
                flagPart.setColor(THIRD_COLOR);
                flagPart.setFillColor(THIRD_COLOR);
                break;
        }
    }
}