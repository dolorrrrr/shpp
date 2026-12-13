package com.shpp.p2p.cs.dbelinskyi.assignment3;

import com.shpp.cs.a.console.TextProgram;

/*
 * Числа градини.
 * Код реалізує таку задачу:
 * 1. Бере будь яке додатне ціле число n
 * 2. Якщо n - парне, то ділить його на 2
 * 3. Якщо n - непарне, то множить на 3 і додає 1.
 * 4. Повторювати все, допоки n не дорівнює 1
 */

//todo також варто переглянути всі лекції з точки зору try catch
public class Assignment3Part2 extends TextProgram {

    public void run() { //todo суто функціонально завдання виконане. Лишилось покращити перевірки введених чисел, можна збільшити діапазон. Ну і також декомпозиція коментарі само собою

        int startNumber = readCorrectInt();

        while (startNumber != 1) {
            if (startNumber % 2 == 0) {
                print((int) startNumber + " is even so I take half: ");
                startNumber /= 2;
                println(startNumber);
            } else {
                print((int) startNumber + " is odd so I make 3n + 1: ");
                startNumber = (startNumber * 3) + 1;
                println(startNumber);
            }
        }

        println("The End");
    }

    private int readCorrectInt() {
        int userNumber = readInt("Enter a number: ");

        while (!checkIsNumberCorrect(userNumber)) {
            userNumber = readInt("Wrong number, try another one: ");
        }

        return userNumber;
    }

    private boolean checkIsNumberCorrect(int number) {
        return number > 1 && number < (2147483647 / 3); //todo перевірити правильність значень. Переглянути числа які є непарними і парними, адже парних більший можливий діапазон, так як воно ділиться на два все одно. Тобто поділене на два це число має бути не більше, ніж третина максимального значення інта
    }
}
//