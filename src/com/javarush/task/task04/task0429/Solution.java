package com.javarush.task.task04.task0429;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Положительные и отрицательные числа
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(reader.readLine());
        int b = Integer.parseInt(reader.readLine());
        int c = Integer.parseInt(reader.readLine());

        neg(a, b, c);
        pol(a, b, c);
    }
    
    public static void pol (int a, int b, int c){
        if (a > 0 && b > 0 && c > 0) System.out.println("количество положительных чисел: 3");
        
        if (a > 0 && b > 0 && c <= 0 || 
            a > 0 && b <= 0 && c > 0 || 
            a <= 0 && b > 0 && c > 0) 
            System.out.println("количество положительных чисел: 2");
            
        if (a > 0 && b <= 0 && c <= 0 || 
            a <= 0 && b <= 0 && c > 0 || 
            a <= 0 && b > 0 && c <= 0 ) 
            System.out.println("количество положительных чисел: 1");
            
        if (a <= 0 && b <= 0 && c <= 0) 
            System.out.println("количество положительных чисел: 0");
    }
    
    public static void neg (int a, int b, int c){
        if (a < 0 && b < 0 && c < 0) System.out.println("количество отрицательных чисел: 3");
        
        if (a < 0 && b < 0 && c >= 0 || 
            a < 0 && b >= 0 && c < 0 || 
            a >= 0 && b < 0 && c < 0) 
            System.out.println("количество отрицательных чисел: 2"); 
        
        if (a < 0 && b >= 0 && c >= 0 || 
            a >= 0 && b >= 0 && c < 0 || 
            a >= 0 && b < 0 && c >= 0 ) 
            System.out.println("количество отрицательных чисел: 1");
        
        if (a >= 0 && b >= 0 && c >= 0) 
            System.out.println("количество отрицательных чисел: 0");
    }    
}

