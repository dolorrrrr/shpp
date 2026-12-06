package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2AdditionalPart1 extends WindowProgram {

    //Determine the dimensions of the head — its height and width
    private static final double HEAD_WIDTH = 200;
    private static final double HEAD_HEIGHT = 250;
    //Defines the size of the eye, its radius
    private static final double EYE_RADIUS = 30;
    //Defines the size of the mouth, its height and width
    private static final double MOUTH_WIDTH = 100;
    private static final double MOUTH_HEIGHT = 30;


    /**
     * Bonus Task 1: Robot Face
     * Draw a robot's face
     * A centered rectangle with borders
     * Inside it, there are two circles—the eyes—and one rectangle—the mouth.
     * The width of the CENTERS of the eyes is one-fourth of the width from the edges
     * The height of the centers of the eyes is one-fourth of the length
     * The mouth is centered horizontally and is located one-fourth of the face’s height from the bottom
     */
    public void run() {

        // 1. Draw the face
        // 2. Draw the eyes
        // 3. Draw the mouth

        // Here, we store the shape of the face in a variable, since we need to pass its dimensions to other functions
        GRect faceBackground = drawFaceBackground();

        drawEyes(faceBackground);
        drawMouth(faceBackground);
    }

    /**
     * Draws a filled-in face shape
     *
     * @return Returns a face shape object of type GRect
     */
    private GRect drawFaceBackground() {
        double coordinateX = (getWidth() / 2.0) - (HEAD_WIDTH / 2.0);
        double coordinateY = (getHeight() / 2.0) - (HEAD_HEIGHT / 2.0);

        GRect face = new GRect(coordinateX, coordinateY, HEAD_WIDTH, HEAD_HEIGHT);

        face.setFilled(true);
        face.setFillColor(Color.GREEN);

        add(face);

        return face;
    }

    /**
     * Draws two eyes on the created face
     *
     * @param faceBackground a face shape object; required to determine the coordinates of the eye centers; type: GRect
     */
    private void drawEyes(GRect faceBackground) {
        // The Y coordinate is the same for both eyes, so we set it right away
        double coordinateY = faceBackground.getY() + (faceBackground.getHeight() / 4.0) - EYE_RADIUS;

        for (int i = 1; i <= 2; i++) {
            GOval eye = new GOval(getEyeCoordinateX(i, faceBackground), coordinateY, EYE_RADIUS * 2, EYE_RADIUS * 2);
            eye.setFilled(true);
            eye.setFillColor(Color.YELLOW);
            add(eye);

        }
    }

    /**
     * Draws a mouth on the created face
     *
     * @param faceBackground a face shape object, required to determine the mouth's coordinates; type: GRect
     */
    private void drawMouth(GRect faceBackground) {
        // Defining the coordinates for the mouth; I'm aligning them specifically to the face (well, in case we want the face to be off-center in the window)

        // Along the X-axis, the center of the mouth is at the center of the face, so we add half the width of the face minus half the width of the mouth to the face's starting coordinate
        double coordinateX = faceBackground.getX() + (faceBackground.getWidth() / 2.0) - (MOUTH_WIDTH / 2.0);
        // Along the Y-axis, the center of the mouth is located at 1/4 of the way from the bottom of the face. That is, 3/4 of the way from the face's starting coordinate
        double coordinateY = faceBackground.getY() + (faceBackground.getHeight() / 4.0 * 3.0) - (MOUTH_HEIGHT / 2.0);

        GRect mouth = new GRect(coordinateX, coordinateY, MOUTH_WIDTH, MOUTH_HEIGHT);
        mouth.setFilled(true);

        add(mouth);
    }

    /**
     * Determines the X coordinate for the eyes, depending on whether it is the first or second eye
     *
     * @param eyeNumber      Eye number, type int
     * @param faceBackground Face shape object, required to determine the coordinate
     * @return Returns the X coordinate for this specific eye. Type double
     */
    private double getEyeCoordinateX(int eyeNumber, GRect faceBackground) {
        if (eyeNumber == 1) {
            // The eyes are located one-fourth of the face's width from the edge of the face.
            // In other words, the first eye is 1/4 of the face's width from the face's starting coordinate
            return faceBackground.getX() + faceBackground.getWidth() / 4.0 - EYE_RADIUS;
        } else {
            // This is the second eye, located 3/4 of the face's width from the face's starting coordinate
            return faceBackground.getX() + faceBackground.getWidth() / 4.0 * 3.0 - EYE_RADIUS;
        }
    }
}
