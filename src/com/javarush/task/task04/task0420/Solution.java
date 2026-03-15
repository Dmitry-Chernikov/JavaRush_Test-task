package com.javarush.task.task04.task0420;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Сортировка трех чисел
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(reader.readLine());
        int b = Integer.parseInt(reader.readLine());
        int c = Integer.parseInt(reader.readLine());
        int buf = 0;
        
        if (b > a){
            buf = a;
            a = b;
            b = buf;
        }
        if (c > a){
            buf = a;
            a = c;
            c = buf;
        }
        if (c > b){
            buf = b;
            b = c;
            c = buf;
        }
        System.out.printf("%d %d %d", a, b, c);
    }
}
