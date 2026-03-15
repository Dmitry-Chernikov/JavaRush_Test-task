package com.javarush.task.task07.task0718;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* 
Проверка на упорядоченность
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<String> list = new ArrayList<>();
        int max = 0;

        for (int i = 0; i < 10; i++) {
            list.add(reader.readLine());
        }

        for (String s : list) {
            if (s.length() > max) {
                max = s.length();
            } else {
                System.out.println(list.indexOf(s));
                break;
            }
        }
    }
}

