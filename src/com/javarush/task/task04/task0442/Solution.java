package com.javarush.task.task04.task0442;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Суммирование
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int sum = 0;
        for (;true;){
            int r = Integer.parseInt(reader.readLine());
            if (r == -1) {
                sum += r;
                System.out.println(sum);
                break;
            }
            sum += r;
        }

    }
}
