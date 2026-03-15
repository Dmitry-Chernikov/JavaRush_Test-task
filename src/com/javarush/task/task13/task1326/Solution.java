package com.javarush.task.task13.task1326;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/* 
Сортировка четных чисел из файла
*/

public class Solution {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        List<Integer> list = new ArrayList<>();
        try {
            InputStream inputStream = new FileInputStream(reader.readLine());
            BufferedReader bufferedFileReader = new BufferedReader(new InputStreamReader(inputStream));
            while (bufferedFileReader.ready()) {
                list.add(Integer.parseInt(bufferedFileReader.readLine()));
            }
            inputStream.close();
            reader.close();
            bufferedFileReader.close();

            Collections.sort(list);
            for (Integer i : list) {
                if (i % 2 == 0) {
                    System.out.println(i);
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }
}
