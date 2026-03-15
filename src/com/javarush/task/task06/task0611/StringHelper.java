package com.javarush.task.task06.task0611;

/* 
Класс StringHelper
*/

public class StringHelper {
    public static String multiply(String text) {
        String result = "";
        for (int i = 0; i < 5; i++) {
            if (i == 0) {
                result = text;
            } else {
                result = result + text;
            }
        }
        return result;
    }

    public static String multiply(String text, int count) {
        String result = "";
        for (int i = 0; i < count; i++) {
            if (i == 0) {
                result = text;
            } else {
                result = result + text;
            }
        }
        return result;
    }

    public static void main(String[] args) {

    }
}
