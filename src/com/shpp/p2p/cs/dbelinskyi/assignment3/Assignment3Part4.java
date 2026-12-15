package com.shpp.p2p.cs.dbelinskyi.assignment3;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment3Part4 extends WindowProgram {

    // ПРИБЛИЗНІ розміри вікна - ширина та висота
    public static final int APPLICATION_WIDTH = 1100;
    public static final int APPLICATION_HEIGHT = 1000;

    // Розміри цеглин - ширина та висота
    private static final double BRICK_WIDTH = 100;
    private static final double BRICK_HEIGHT = 50;

    // Визначає кількість цеглин на нижній ланці.
    // Не більше, ніж ширина вікна / ширина цеглини
    private static final int BRICKS_IN_BASE = 9;

    // Визначають кольори фону, цеглин, їх країв
    private static final Color COLOR_OF_BOUNDS = new Color(134, 124, 227);
    private static final Color COLOR_OF_BRICK = new Color(50, 39, 188);
    private static final Color COLOR_OF_BACKGROUND = new Color(134, 124, 227);

    /**
     * Створює на екрані піраміду і визначає фон для вікна
     */
    public void run() {
        setBackground(COLOR_OF_BACKGROUND); //Так трохи красивіше як на мене, ніж звичайний білий фон
        createPyramid();
    }

    /**
     * Створює піраміду з цеглин на екрані
     */
    private void createPyramid(){
        // Стартові значення координат, в процесі вони ще будуть змінюватись
        double coordY = getHeight() - BRICK_HEIGHT;
        double coordX = getCenteredCoordX(BRICKS_IN_BASE);

        // Змінна, яка визначає, скільки саме на цьому рядку має бути цеглин. Починаємо з найменшого
        int currentBricks = BRICKS_IN_BASE;

        // Допоки кільіксть цеглин більше нуля, тобто хоча б 1:
        // - створюємо ряд цеглин
        // - зменшуємо кількість цеглин на 1 для наступної ітерації
        // - зменшуємо координату Y на висоту цеглини для настуної ітерації
        // - перераховуємо відцентровану координату Х за оновленою кількістю цеглин
        while (currentBricks > 0) {
            createBrickRow(coordX, coordY, currentBricks);
            currentBricks -= 1;
            coordY -= BRICK_HEIGHT;
            coordX = getCenteredCoordX(currentBricks);
        }
    }

    /**
     * Визначає координату Х, за якою буде побудовано ВІДЦЕНТРОВАНИЙ ряд цеглин.
     * Формула: (Ширина вікна / 2) - (Кількість цеглин * ширину цеглини / 2)
     *
     * @param amountOfBricks Кількість цеглин в ряді. Тип int
     * @return Координата Х для відцентрованого ряду. Тип double
     */
    private double getCenteredCoordX (int amountOfBricks) {
        return (getWidth() / 2.0) - (amountOfBricks * BRICK_WIDTH / 2.0); //todo приведення типів
    }

    /**
     * Створює один ряд цеглин в піраміді
     *
     * @param coordX Координата Х, за якою буде створено кожну цеглину в ряді. Після кожного створення цеглини збільшується на ширину цеглини для наступної ітерації. Тип double
     * @param coordY Координата Y, за якою буде створено ряд. Потрібна для передачі іншому методу
     * @param currentBricks Кількість цеглин, які має бути створено конкретно в цьому ряді піраміди. Тип int
     */
    private void createBrickRow(double coordX, double coordY, int currentBricks) {
        for (int i = 0; i < currentBricks; i++) {
            createBrick(coordX, coordY);
            coordX += BRICK_WIDTH;
        }
    }

    /**
     * Створює на екрані в заданих координатах одну цеглину
     *
     * @param coordX Координата Х, на якій має бути створено цеглину. Тип double
     * @param coordY Координата Y, на якій має бути створено цеглину. Тип double
     */
    private void createBrick(double coordX, double coordY) {
        GRect brick = new GRect(coordX, coordY, BRICK_WIDTH, BRICK_HEIGHT);

        brick.setFilled(true);
        brick.setColor(COLOR_OF_BOUNDS);
        brick.setFillColor(COLOR_OF_BRICK);

        add(brick);
    }
}