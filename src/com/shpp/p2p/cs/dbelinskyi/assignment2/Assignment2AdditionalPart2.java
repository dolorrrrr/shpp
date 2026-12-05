package com.shpp.p2p.cs.dbelinskyi.assignment2;

import com.shpp.cs.a.console.TextProgram;

public class Assignment2AdditionalPart2 extends TextProgram {

    /**
     * Додаткова задача 2: Fizz Bazz Buzz
     * Це гра, в якій люди по черзі перелічують числа (включно з нулем)
     * Якщо число ділиться на 3 - треба сказати Fizz
     * Якщо число ділиться на 5 - треба сказати Bazz
     * Якщо число ділиться і на 3 і на 5 - треба сказати Buzz
     * Програма повинна питати у користувача до якого числа всі мають рахувати
     * Рішення:
     * 1. Питаємо число у користувача
     * 2. Перелічуємо всі числа
     */
    public void run(){
        int lastNumber = readInt("Until what number will the game run: ");

        for(int i = 0; i < lastNumber; i++){
            sayAnswer(i);
        }
    }

    /**
     * Виводить на екран правильну відповідь - число, або Fizz Bazz Buzz
     *
     * @param currentNumber Поточне число, тип int
     */
    private void sayAnswer(int currentNumber){
        boolean dividedIntoThree = currentNumber % 3 == 0;
        boolean dividedIntoFive = currentNumber % 5 == 0;

        //В першу чергу треба перевірити ділення і на 3 і на 5
        //Бо в інакшому випадку отримаємо неправильну відповідь
        if (dividedIntoFive && dividedIntoThree){
            println("Buzz");
        } else if (dividedIntoThree) {
            println("Fizz");
        } else if (dividedIntoFive){
            println("Bazz");
        } else {
            println(currentNumber);
        }
    }
}
