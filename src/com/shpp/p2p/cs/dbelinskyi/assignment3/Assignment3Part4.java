package com.shpp.p2p.cs.dbelinskyi.assignment3;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment3Part4 extends WindowProgram {

    public static final int APPLICATION_WIDTH = 1100;
    public static final int APPLICATION_HEIGHT = 1000;


    private static final double BRICK_WIDTH = 100;
    private static final double BRICK_HEIGHT = 60;

    private static final int BRICKS_IN_BASE = 9;

    private static final Color COLOR_OF_BOUNDS = new Color(134, 124, 227);
    private static final Color COLOR_OF_BRICK = new Color(50, 39, 188);
    private static final Color COLOR_OF_BACKGROUND = new Color(134, 124, 227);


    public void run() {
        setBackground(COLOR_OF_BACKGROUND);
        createPyramide();
    }

    private void createPyramide(){
        double coordY = getHeight() - BRICK_HEIGHT;
        double coordX = getCenteredCoordX(BRICKS_IN_BASE);

        int currentBricks = BRICKS_IN_BASE;

        while (currentBricks > 0) {
            createBrickRow(coordX, coordY, currentBricks);
            currentBricks -= 1;
            coordY -= BRICK_HEIGHT;
            coordX = getCenteredCoordX(currentBricks);
        }
    }


    private double getCenteredCoordX (int amountOfBricks) {
        return (getWidth() / 2.0) - (amountOfBricks * BRICK_WIDTH / 2.0); //todo приведення типів
    }

    private void createBrickRow(double coordX, double coordY, int currentBricks) {
        for (int i = 0; i < currentBricks; i++) {
            createBrick(coordX, coordY);
            coordX += BRICK_WIDTH;
        }
    }

    private void createBrick(double coordX, double coordY) {
        GRect brick = new GRect(coordX, coordY, BRICK_WIDTH, BRICK_HEIGHT);
        brick.setFilled(true);
        brick.setColor(COLOR_OF_BOUNDS);
        brick.setFillColor(COLOR_OF_BRICK);
        add(brick);
    }
}
