package com.javarush.task.task07.task0708;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* 
Самая длинная строка
*/

public class Solution {
    private static ArrayList<String> strings;

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Solution.strings = new ArrayList<String>();
        int lenMax = 0;

        for (int i = 0; i < 5; i++) {
            Solution.strings.add(reader.readLine());
            if (Solution.strings.get(i).length() > lenMax) {
                lenMax = Solution.strings.get(i).length();
            }
        }

        for (String string : Solution.strings) {
            if (string.length() == lenMax) {
                System.out.println(string);
            }
        }

    }
}
