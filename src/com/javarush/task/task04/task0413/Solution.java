package com.javarush.task.task04.task0413;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
День недели
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String day;
        switch (Integer.parseInt(reader.readLine())){
            case 1: day = "понедельник"; break;
            case 2: day = "вторник"; break;
            case 3: day = "среда"; break;
            case 4: day = "четверг"; break;
            case 5: day = "пятница"; break;
            case 6: day = "суббота"; break;
            case 7: day = "воскресенье"; break;
            default: day = "такого дня недели не существует";
            
        }
        System.out.println(day);
    }
}