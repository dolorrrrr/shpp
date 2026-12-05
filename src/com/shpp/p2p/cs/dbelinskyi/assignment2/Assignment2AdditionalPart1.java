package com.shpp.p2p.cs.dbelinskyi.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2AdditionalPart1 extends WindowProgram {

    private static final double HEAD_WIDTH = 200;
    private static final double HEAD_HEIGHT = 250;

    private static final double EYE_RADIUS = 30;

    private static final double MOUTH_WIDTH = 100;
    private static final double MOUTH_HEIGHT = 30;


    /**
     * Додаткова задача 1: обличчя робота
     * Треба намалювати обличчя робота
     * Прямокутник, центрований, з бордюрами
     * В ньому два кола - очі, один прямокутник - рот.
     * Ширина ЦЕНТРІВ очей знаходиться на четверті ширини від країв
     * Висота центрів очей на четверті від довжини
     * Рот центрований по ширині, знаходиться в четверті обличчя від низу
     */
    public void run(){
        GRect faceBackground = drawFaceBackground();

        drawEyes(faceBackground);
        drawMouth(faceBackground);
    }

    private GRect drawFaceBackground(){
        double coordinateX = (getWidth() / 2.0) - (HEAD_WIDTH / 2.0);
        double coordinateY = (getHeight() / 2.0) - (HEAD_HEIGHT / 2.0);

        GRect face = new GRect(coordinateX, coordinateY, HEAD_WIDTH, HEAD_HEIGHT);

        face.setFilled(true);
        face.setFillColor(Color.GREEN);

        add(face);

        return face;
    }

    private void drawEyes(GRect faceBackground){
        double coordinateY = faceBackground.getY() + (faceBackground.getHeight() / 4) - EYE_RADIUS;

        for(int i = 1; i <= 2; i ++){
            GOval eye = new GOval(getEyeCoordinateX(i, faceBackground), coordinateY, EYE_RADIUS * 2, EYE_RADIUS * 2);
            eye.setFilled(true);
            eye.setFillColor(Color.YELLOW);
            add(eye);

        }
    }

    private void drawMouth(GRect faceBackground){
        double coordinateX = faceBackground.getX() + (faceBackground.getWidth() / 2) - (MOUTH_WIDTH / 2);
        double coordinateY = faceBackground.getY() + (faceBackground.getHeight() / 4 * 3) - (MOUTH_HEIGHT / 2);

        GRect mouth = new GRect(coordinateX, coordinateY, MOUTH_WIDTH, MOUTH_HEIGHT);
        mouth.setFilled(true);

        add(mouth);
    }

    private double getEyeCoordinateX(int eyeNumber, GRect faceBackground){
        if(eyeNumber == 1){
            return faceBackground.getX() + faceBackground.getWidth() / 4 - EYE_RADIUS;
        }
        else {
            return faceBackground.getX() + faceBackground.getWidth() / 4 * 3 - EYE_RADIUS;
        }
    }

}
