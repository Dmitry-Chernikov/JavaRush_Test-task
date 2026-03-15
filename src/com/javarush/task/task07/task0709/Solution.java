package com.javarush.task.task07.task0709;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* 
Выражаемся покороче
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<String> list = new ArrayList<>();
        int lenMin = 0;

        for (int i = 0; i < 5; i++) {
            list.add(reader.readLine());
            if (i == 0) {
                lenMin = list.get(i).length();
            }

            if (list.get(i).length() < lenMin) {
                lenMin = list.get(i).length();
            }
        }

        for (String s : list) {
            if (s.length() == lenMin) {
                System.out.println(s);
            }
        }
    }
}
