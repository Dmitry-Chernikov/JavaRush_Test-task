package com.javarush.task.task05.task0507;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Среднее арифметическое
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int buf = 0, sum = 0;
        int i;
        for (i = 0; (buf = Integer.parseInt(reader.readLine())) != -1 ; i++){
            sum += buf; 
        }
        System.out.println((float)sum / (float)i);
    }
}
