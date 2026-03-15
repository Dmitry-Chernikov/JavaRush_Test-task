package com.javarush.task.task04.task0426;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Ярлыки и числа
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(reader.readLine());
        /* Ввести с клавиатуры целое число.
         Вывести на экран его строку-описание следующего вида:
            "отрицательное четное число" - если число отрицательное и четное,
            "отрицательное нечетное число" - если число отрицательное и нечетное,
            "ноль" - если число равно 0,
            "положительное четное число" - если число положительное и четное,
            "положительное нечетное число" - если число положительное и нечетное.
         */
        if (a > 0 && a%2 > 0){
            System.out.println("положительное нечетное число");
        }else if (a > 0 && a%2 == 0){
            System.out.println("положительное четное число");
        }else if (a < 0 && a%2 > 0){
            System.out.println("отрицательное нечетное число");
        }else if (a < 0 && a%2 == 0){
            System.out.println("отрицательное четное число");
        }else {
            System.out.println("ноль");
        }


    }
}
