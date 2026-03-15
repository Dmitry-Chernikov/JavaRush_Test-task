package com.javarush.task.task06.task0605;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* 
Контролируем массу тела
*/

public class Solution {

    public static void main(String[] args) throws IOException {
        BufferedReader bis = new BufferedReader(new InputStreamReader(System.in));
        double weight = Double.parseDouble(bis.readLine());
        double height = Double.parseDouble(bis.readLine());

        Body.calculateMassIndex(weight, height);
    }

    public static class Body {
        public static void calculateMassIndex(double weight, double height) {
            Double indMas = weight / Math.pow(height, 2);

            if (indMas < 18.5) System.out.println("Недовес: меньше чем 18.5");
            if (18.5 < indMas && indMas < 25.0) System.out.println("Нормальный: между 18.5 и 25");
            if (25.0 < indMas && indMas < 30.0) System.out.println("Избыточный вес: между 25 и 30");
            if (30.0 < indMas) System.out.println("Ожирение: 30 или больше");
        }
    }
}
