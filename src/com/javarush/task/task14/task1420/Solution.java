package com.javarush.task.task14.task1420;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
НОД
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(reader.readLine());
        int b = Integer.parseInt(reader.readLine());

        System.out.println(NOD(a, b));
    }

    public static int NOD(int a, int b) {
        if (a == b) {
            return a;
        } else if (a > b) {
            return NOD(a - b, b);
        } else {
            return NOD(a, b - a);
        }
    }
}
