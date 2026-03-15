package com.javarush.task.task13.task1319;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.InputStreamReader;

/* 
Писатель в файл с консоли
*/

public class Solution {
    public static void main(String[] args) {

        try{
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            FileWriter writer = new FileWriter(reader.readLine());
            BufferedWriter bufferedWriter = new BufferedWriter(writer);

            while (true) {
                String line = reader.readLine();
                bufferedWriter. write(line+"\n");
                if (line.equals("exit")) {
                    break;
                }
            }
            writer.close();
            bufferedWriter.close();
            reader.close();
        }
        catch (Exception e) {
            System.out.println(e.getStackTrace());
        }
    }
}
