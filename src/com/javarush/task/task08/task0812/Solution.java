package com.javarush.task.task08.task0812;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* 
Cамая длинная последовательность
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            list.add(Integer.parseInt(reader.readLine()));
        }
        int count = 0;
        int maxCount = 0;
        int index = 0;

        for (int i = 0; i < list.size(); i++) {
            for (int j = i; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    count++;
                    index = j;
                } else {
                    break;
                }
            }
            if (count >= maxCount) {
                maxCount = count;
                count = 0;
                if(index == list.size() - 1){
                    break;
                } else {
                    i = index;
                }
            }else{
                count = 0;
                if(index == list.size() - 1){
                    break;
                } else {
                    i = index;
                }
            }
        }

        System.out.println(maxCount);
    }
}

/*public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            list.add(Integer.parseInt(reader.readLine()));
        }

        int maxCount = 1; // Минимальная последовательность всегда 1
        int currentCount = 1;

        for (int i = 1; i < list.size(); i++) {
            // Используем equals для корректного сравнения значений Integer
            if (list.get(i).equals(list.get(i - 1))) {
                currentCount++;
            } else {
                currentCount = 1;
            }

            if (currentCount > maxCount) {
                maxCount = currentCount;
            }
        }

        System.out.println(maxCount);
    }
}*/
