package com.javarush.task.task04.task0424;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Три числа
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(reader.readLine());
        int b = Integer.parseInt(reader.readLine());
        int c = Integer.parseInt(reader.readLine());
        int buf = 0;
        
        if (a == b || b == c || a == c){
            if (a == b) buf = 3;
            
            if (b == c) buf = 1;
            
            if (a == c) buf = 2;
            
            System.out.println(buf);
        }
    }
}
