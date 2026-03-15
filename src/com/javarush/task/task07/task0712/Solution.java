package com.javarush.task.task07.task0712;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* 
Самые-самые
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<String> list = new ArrayList<>();
        int minLen = 0, maxLen = 0;

        for (int i = 0; i < 10; i++) {
            list.add(reader.readLine());

            if (i == 0) {
                minLen = list.get(i).length();
            }

            if (list.get(i).length() > maxLen) {
                maxLen = list.get(i).length();
            }

            if (list.get(i).length() < minLen) {
                minLen = list.get(i).length();
            }
        }

        for(String s : list) {
            if (s.length() == maxLen || s.length() == minLen) {
                System.out.println(s);
                break;
            }
        }
    }
}
