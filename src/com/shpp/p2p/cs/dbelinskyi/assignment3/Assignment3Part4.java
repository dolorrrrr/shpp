package com.shpp.p2p.cs.dbelinskyi.assignment3;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment3Part4 extends WindowProgram {

    public static final int APPLICATION_WIDTH = 1100;
    public static final int APPLICATION_HEIGHT = 400;


    private static final double BRICK_WIDTH = 100;
    private static final double BRICK_HEIGHT = 30;

    private static final int BRICKS_IN_BASE = 10;


    public void run() {
        GRect brick = new GRect(0, 0, BRICK_WIDTH, BRICK_HEIGHT);
        brick.setFilled(true);
        brick.setColor(Color.BLACK);
        brick.setFillColor(Color.CYAN);
        add(brick);

    }

}
