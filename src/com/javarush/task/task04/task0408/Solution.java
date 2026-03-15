package com.javarush.task.task04.task0408;

/* 
Хорошо или плохо?
*/

public class Solution {
    public static void main(String[] args) {
        compare(3);
        compare(6);
        compare(5);
    }

    public static void compare(int number) {
       if (number < 5){
           System.out.printf("Число меньше 5\n");
       }
       if (number > 5){
           System.out.printf("Число больше 5\n");
       }
       if (number == 5){
           System.out.printf("Число равно 5\n");
       }

    }
}