package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;//todo what is this?


public class Assignment2Part3 extends WindowProgram {
    /* Constants controlling the relative positions of the
     * three toes to the upper-left corner of the pawprint.
     *
     * (Yes, I know that actual pawprints have four toes.
     * Just pretend it's a cartoon animal. ^_^)
     */
    static final double FIRST_TOE_OFFSET_X = 0;
    static final double FIRST_TOE_OFFSET_Y = 20;
    static final double SECOND_TOE_OFFSET_X = 30;
    static final double SECOND_TOE_OFFSET_Y = 0;
    static final double THIRD_TOE_OFFSET_X = 60;
    static final double THIRD_TOE_OFFSET_Y = 20;

    /* The pos of the heel relative to the upper-left
     * corner of the pawprint.
     */
    static final double HEEL_OFFSET_X = 20;
    static final double HEEL_OFFSET_Y = 40;

    /* Each toe is an oval with this width and height. */
    static final double TOE_WIDTH = 20;
    static final double TOE_HEIGHT = 30;

    /* The heel is an oval with this width and height. */
    static final double HEEL_WIDTH = 40;
    static final double HEEL_HEIGHT = 60;

    /* The default W and H of the window. These constants will tell Java to
     * create a window whose size is *approximately* given by these dimensions. You should
     * not directly use these constants in your program; instead, use getWidth() and
     * getHeight(), which return the *exact* width and height of the window.
     */
    public static final int APPLICATION_WIDTH = 300;
    public static final int APPLICATION_HEIGHT = 300;

    public void run() {
        drawPaw(20, 20);
        drawPaw(180, 70);
    }

    /**
     * Draws a pawprint. The parameters should specify the upper-left corner of the
     * bounding box containing that pawprint.
     *
     * @param x The x coord of the up-left corner of the bounding box for the pawprint.
     * @param y The y coord of the up-left corner
     */
    void drawPaw(double x, double y) {
        // here is your turn to type some code!!

        //create an invisible square that will serve as the background for one paw; it doesn't need to be displayed on the screen—we only need its coordinates
        GRect backgroundOfOnePaw = new GRect(x, y, TOE_WIDTH + TOE_WIDTH + HEEL_WIDTH, (TOE_WIDTH * 2) + HEEL_HEIGHT);

        createToes(backgroundOfOnePaw);
        createHeel(backgroundOfOnePaw);

    }

    /**
     * Creates three paw toes
     * Prerequisites: A plane has been created relative to which the toes are to be positioned; their coordinates are specified by constants
     * Result: Three paw toes are added to the screen
     *
     * @param background Passes the coordinates of the plane relative to which the shapes are to be positioned; type GRect
     */
    private void createToes(GRect background) {
        drawToe(FIRST_TOE_OFFSET_X, FIRST_TOE_OFFSET_Y, background);
        drawToe(SECOND_TOE_OFFSET_X, SECOND_TOE_OFFSET_Y, background);
        drawToe(THIRD_TOE_OFFSET_X, THIRD_TOE_OFFSET_Y, background);
    }

    /**
     * Creates the heel
     * Prerequisites: A plane has been created relative to which the heel is to be positioned; its coordinates are specified by constants
     * Result: One heel is added to the screen
     *
     * @param background Passes the coordinates of the plane relative to which the shapes are to be positioned; type GRect
     */
    private void createHeel(GRect background) {
        GOval heel = new GOval(background.getX() + HEEL_OFFSET_X, background.getY() + HEEL_OFFSET_Y, HEEL_WIDTH, HEEL_HEIGHT);
        heel.setFilled(true);
        add(heel);
    }

    /**
     * Creates a single finger and adds it to the screen
     * Prerequisite: A plane has been created relative to which the shape is to be positioned. The coordinates of the shape and the plane itself are provided as input.
     * Result: One finger is created based on the specified arguments
     *
     * @param x          The finger’s x-coordinate relative to the created background plane; type double
     * @param y          The finger’s y-coordinate relative to the created background plane; type double
     * @param background Passes the coordinates of the plane relative to which the figures are to be positioned; type GRect
     */
    private void drawToe(double x, double y, GRect background) {
        GOval toe = new GOval(background.getX() + x, background.getY() + y, TOE_WIDTH, TOE_HEIGHT);
        toe.setFilled(true);
        add(toe);
    }

}
