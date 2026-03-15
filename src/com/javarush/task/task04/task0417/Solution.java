package com.javarush.task.task04.task0417;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Существует ли пара?
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int a[] = new int[3];
        for (int i = 0; i < a.length; i++) {
            a[i] = Integer.parseInt(reader.readLine());
        }

        // Проверяем, равны ли все элементы массива
        boolean allEqual = true;
        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[0]) {
                allEqual = false;
                break;
            }
        }

        if (!allEqual){
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a.length; j++) {
                    if (i != j && a[i] == a[j]) {
                        System.out.print(a[j] + " ");
                    }
                }
            }
        }else{
            for (int i = 0; i < a.length; i++) {
                System.out.print(a[i] + " ");
            }
        }

    }
}