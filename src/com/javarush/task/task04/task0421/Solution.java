package com.javarush.task.task04.task0421;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Настя или Настя?
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reder =new BufferedReader(new InputStreamReader(System.in));
        String s1 = reder.readLine();
        String s2 = reder.readLine();
        if (s1.length() == s2.length()){
            if (s1.equals(s2)){
                System.out.println("Имена идентичны");
            } else {
                System.out.println("Длины имен равны");
            }
        }
    }
}
