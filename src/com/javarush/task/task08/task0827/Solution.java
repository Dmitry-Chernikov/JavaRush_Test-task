package com.javarush.task.task08.task0827;

import java.util.Date;

/* 
Работа с датой
*/

public class Solution {
    public static void main(String[] args) {
        System.out.println(isDateOdd("JANUARY 2 2020"));
    }

    public static boolean isDateOdd(String date) {
        Date date1 = new Date(date);
        Date date2 = new Date(date1.getYear(), 0, 0);
        long ms = date1.getTime() - date2.getTime();
        long msDay = 24 * 60 * 60 * 1000;
        int dayCount = (int) (ms / msDay);
        return dayCount % 2 != 0;
    }
}
