package com.javarush.task.task04.task0412;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Положительное и отрицательное число
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int val = Integer.parseInt(reader.readLine());
        
        if (val == 0) {
            System.out.println(val);
        }
        if (val < 0){
            System.out.println(val + 1);
        }
        if (val > 0){
            System.out.println(val + val);
        }
    }

}