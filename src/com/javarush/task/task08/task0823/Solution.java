package com.javarush.task.task08.task0823;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;

/* 
Омовение Рамы
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String string = reader.readLine();
        char[] array = string.toCharArray();

        for (int i = 0; i < array.length; i++){
            if (i == 0){
                if (array[i] != ' '){
                    array[i] = Character.toUpperCase(array[i]);
                }
            }
            if (i != array.length - 1){
                if (array[i] == ' '){
                    if (array[i + 1 ] != ' '){
                        array[i + 1] = Character.toUpperCase(array[i + 1]);
                    }
                }
            }

        }
        System.out.println(new String(array));
    }
}
