package com.javarush.task.task05.task0528;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* 
Вывести на экран сегодняшнюю дату
*/

public class Solution {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println(date.getDate() + " " + (date.getMonth() + 1) + " " + (date.getYear() + 1900) );

    }
}