package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.graphics.WindowProgram;
import acm.graphics.GOval;
import java.awt.*;

public class Assignment2Part6 extends WindowProgram{

    // Ширина і довжина вікна
    public static final int APPLICATION_WIDTH = 1000;
    public static final int APPLICATION_HEIGHT = 300;
    // Кількість сегментів (кілець) гусениці
    private static final int NUMBER_OF_SEGMENTS = 10;
    // Розмір сегменту (діаметер)
    private static final double DIAMETER_OF_SEGMENT = 100;
    // Визначення кольору кордону сегменту і кольору самого сегменту
    private static final Color BOUNDS_OF_SEGMENT = new Color(13,142,100);
    private static final Color COLOR_OF_SEGMENT = new Color(0,100,0);

    /*
    Короткі записки, бо я не встигну написати перед вимкненням світла

    Метод ран треба переробити. Можна зробити так, щоб діаметр кола був, наприклад, дві треті від висоти вікна
    Визначення координати У мені не подобається, по суті, якщо ми так робимо, то маємо лише два варіанти: або 0,
    або одна третя від висоти вікна. Постійне додавання координати Х теж виглядає так собі
     */

    /*
    Задача 6 - Гусениця
    За допомогою GOval треба створити гусеницю
    Овали мають накладатись один на одного в правильному порядку
    Відцентровувати, чи наприклад, займати весь простір необов'язково
    Колір сегменту має відрізнятись від його країв.
    Також має бути реалізована можливість змінювати кількість сегментів (наприклад через константу)
    */
    public void run(){
        double coordinateX = 0;
        double coordinateY;
        for(int i = 0; i < NUMBER_OF_SEGMENTS; i++) {
            if(i % 2 == 0){
                coordinateY = getHeight() - DIAMETER_OF_SEGMENT * 1.5;
            } else {
                coordinateY = getHeight() - DIAMETER_OF_SEGMENT;
            }
            drawSegment(coordinateX, coordinateY);
            coordinateX += DIAMETER_OF_SEGMENT / 2;
        }


    }

    private void drawSegment(double coordinateX, double coordinateY){
        GOval segment = new GOval(coordinateX, coordinateY, DIAMETER_OF_SEGMENT, DIAMETER_OF_SEGMENT);
        segment.setFilled(true);
        segment.setColor(BOUNDS_OF_SEGMENT);
        segment.setFillColor(COLOR_OF_SEGMENT);
        add(segment);
    }
}
