package com.shpp.p2p.cs.dbelinskyi.assignment3;

import acm.graphics.GLabel;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;


public class Assignment3Part6 extends WindowProgram {

    private static final double MARGIN = 60;

    private static final Color BACKGROUND_COLOR = new Color(134, 124, 227);
    private static final Color FRONT_BACKGROUND_COLOR = new Color(50, 39, 188);
    private static final Color FONT_COLOR = new Color(134, 124, 227);

    private static final String FONT = "Consolas-20-bold";

    public void run() {
        setBackground(BACKGROUND_COLOR);
        GRect frontBackgorund = new GRect(MARGIN, MARGIN, getWidth() - (MARGIN*2), getHeight() - (MARGIN*2));
        frontBackgorund.setFilled(true);
        frontBackgorund.setColor(FRONT_BACKGROUND_COLOR);
        add(frontBackgorund);

        GLabel title = new GLabel("****   ROCKSTAR NORTH   ****");
        title.setFont(FONT);
        title.setLocation(((double)getWidth() / 2) - ((double)title.getWidth() / 2), MARGIN+title.getHeight());
        title.setColor(FONT_COLOR);
        add(title);

    }
}
