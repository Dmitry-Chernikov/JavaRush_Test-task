package com.javarush.task.task04.task0414;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Количество дней в году
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int year = Integer.parseInt(reader.readLine());
        int day = 0; 

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400) == 0 ){
            day = 366;  
        } else {
            day = 365;
        }
        
        System.out.printf("количество дней в году: %d \n", day);
    }
}