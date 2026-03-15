package com.javarush.task.task04.task0416;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Переходим дорогу вслепую
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Double t = (Double.parseDouble(reader.readLine())) % 5;
        String color = "";

        if (t >=0 && t < 3) {
            color = "зелёный";
        }
        if (t >= 3 && t < 4) {
            color = "жёлтый";
        }
        if (t >= 4) {
            color = "красный";
        }
        System.out.println(color);
    }
}