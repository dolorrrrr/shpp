package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.graphics.WindowProgram;
import acm.graphics.GOval;
import java.awt.*;

public class Assignment2Part6 extends WindowProgram{

    // Кількість сегментів (кілець) гусениці
    private static final int NUMBER_OF_SEGMENTS = 10;
    // Розмір сегменту (діаметер)
    private static final double SIZE_OF_SEGMENT = 100;
    // Визначення кольору кордону сегменту і кольору самого сегменту
    private static final Color BOUNDS_OF_SEGMENT = new Color(13,142,100);
    private static final Color COLOR_OF_SEGMENT = new Color(0,100,0);

    /*
    Задача 6 - Гусениця
    За допомогою GOval треба створити гусеницю
    Овали мають накладатись один на одного в правильному порядку
    Відцентровувати, чи наприклад, займати весь простріп необов'язково
    Колір сегменту має відрізнятись від його країв.
    Також має бути реалізована можливість змінювати кількість сегментів (наприклад через константу)
    */
    public void run(){
        double coordinateX = 0;
        double coordinateY;
        for(int i = 0; i < NUMBER_OF_SEGMENTS; i++) {
            if(i % 2 == 0){
                coordinateY = getHeight() - SIZE_OF_SEGMENT * 1.5;
            } else {
                coordinateY = getHeight() - SIZE_OF_SEGMENT;
            }
            drawSegment(coordinateX, coordinateY);
            coordinateX += SIZE_OF_SEGMENT / 2;
        }


    }

    private void drawSegment(double coordinateX, double coordinateY){
        GOval segment = new GOval(coordinateX, coordinateY, SIZE_OF_SEGMENT,SIZE_OF_SEGMENT);
        segment.setFilled(true);
        segment.setColor(BOUNDS_OF_SEGMENT);
        segment.setFillColor(COLOR_OF_SEGMENT);
        add(segment);
    }
}
