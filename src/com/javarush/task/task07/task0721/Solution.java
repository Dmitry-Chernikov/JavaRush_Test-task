package com.javarush.task.task07.task0721;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;

/* 
Минимаксы в массивах
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        int[] array = getInts();
        int maximum = 0;
        int minimum = 0;

        for (int i = 0; i < array.length; i++) {
            if (i == 0) {
                maximum = array[i];
                minimum = array[i];
            } else {
                if (array[i] > maximum) {
                    maximum = array[i];
                }
                if (array[i] < minimum) {
                    minimum = array[i];
                }
            }
        }

        System.out.print(maximum + " " + minimum);
    }

    static public int[] getInts() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int[] list = new int[20];
        for (int i = 0; i < 20; i++) {
            list[i] = Integer.parseInt(reader.readLine());
        }
        return list;
    }
}
