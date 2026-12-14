package com.shpp.p2p.cs.dbelinskyi.assignment3;

import acm.graphics.GCompound;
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

//todo спробуємо зробити типу касетного плеєра, який буде таскати бомбу як dvd і вона буде вибухати як тільки фітіль підійде до кінця. такі відеоплеєри могли передавати 24 кадри в секунду
    private static final String TITLE = "****    ROCKSTAR NORTH    ****";

    private static final double SIZE_OF_BOMB_PIXEL = 15;
    private static final Color COLOR_OF_BOMB = new Color(134, 124, 227);

    private static final long PAUSE_TIME = 1000 / 24;



    GCompound bomb = new GCompound();

    public void run() {
        setBackground(BACKGROUND_COLOR);

        GRect frontBackground = createFrontBackground();
        createLine();



        double bombCoordX = 200;
        double bombCoordY = 100;

        double horizontal_velocity = 10;
        while (true) {
            createBomb(bombCoordX, bombCoordY);
            add(bomb);
            pause(PAUSE_TIME);
            bomb.move(horizontal_velocity,0);
        }

    }

    private GRect createFrontBackground() {
        GRect frontBackground = new GRect(MARGIN, MARGIN, getWidth() - (MARGIN * 2), getHeight() - (MARGIN * 2));
        frontBackground.setFilled(true);
        frontBackground.setColor(FRONT_BACKGROUND_COLOR);
        add(frontBackground);
        return frontBackground;
    }

    private void createLine(){
        GLabel title = new GLabel(TITLE);
        title.setFont(FONT);
        title.setLocation(((double)getWidth() / 2) - ((double)title.getWidth() / 2), MARGIN+title.getHeight());
        title.setColor(FONT_COLOR);
        add(title);
    }


    //Методи, які відповідають за бомбу
    public void createBomb (double coordX, double coordY) {
        GRect background = new GRect(coordX, coordY, SIZE_OF_BOMB_PIXEL * 7, SIZE_OF_BOMB_PIXEL * 11);
        //add(background);//todo delete that shit;


        for(int i = 0; i < 11; i++) {
            createRow(i, background);
        }

    }

    private void createRow(int numberOfRow, GRect background){
        int[] XIndexes = new int[2];
        XIndexes = getPixelXIndexes(numberOfRow);
        for(int i = XIndexes[0]; i <= XIndexes[1]; i++) {

            if(numberOfRow == 5 && i == 2) continue;
            else if (numberOfRow == 6 && i == 1) continue;

            createBombPixel(i, numberOfRow, background);
        }
    }

    private int[] getPixelXIndexes(int indexOfRow){
        int[] XIndexes = new int[2]; // item 0 - start index, item 1 - final index

        switch(indexOfRow) {
            case(0), (2):
                XIndexes[0] = 4;
                XIndexes[1] = 4;
                break;
            case(1), (3):
                XIndexes[0] = 3;
                XIndexes[1] = 3;
                break;
            case(4), (10):
                XIndexes[0] = 2;
                XIndexes[1] = 4;
                break;
            case(5), (9):
                XIndexes[0] = 1;
                XIndexes[1] = 5;
                break;
            case(6), (7), (8):
                XIndexes[0] = 0;
                XIndexes[1] = 6;
                break;
        }
        return XIndexes;
    }

    private void createBombPixel(double indexX, double indexY, GRect background) {
        double coordX = background.getX() + SIZE_OF_BOMB_PIXEL * indexX;
        double coordY = background.getY() + SIZE_OF_BOMB_PIXEL * indexY;

        GRect pixel = new GRect(coordX, coordY, SIZE_OF_BOMB_PIXEL, SIZE_OF_BOMB_PIXEL);
        pixel.setFilled(true);
        pixel.setColor(COLOR_OF_BOMB);
        bomb.add(pixel);
    }
}


//       00  01  02  03  04  05  06
// 00                     1
// 01                 1
// 02                     1
// 03                 1
// 04             1   1   1
// 05         1       1   1   1
// 06     1       1   1   1   1   1
// 07     1   1   1   1   1   1   1
// 08     1   1   1   1   1   1   1
// 09         1   1   1   1   1
// 10             1   1   1