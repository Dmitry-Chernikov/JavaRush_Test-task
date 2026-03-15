package com.javarush.task.task13.task1318;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

/* 
Чтение файла
*/

public class Solution {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        InputStream inputStream;
        try {
            inputStream = new FileInputStream(reader.readLine());
            while (inputStream.available() > 0) {
                System.out.print((char) inputStream.read());
            }
            inputStream.close();
            reader.close();
            reader.close();
        } catch (Exception e) {

        }


    }
}