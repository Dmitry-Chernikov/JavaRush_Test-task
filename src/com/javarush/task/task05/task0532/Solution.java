package com.javarush.task.task05.task0532;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
Задача по алгоритмам Ӏ Java Syntax: 5 уровень, 12 лекция
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int maximum = Integer.parseInt(reader.readLine());

        if (maximum > 0) {
            int max = 0;
            for (int i = 0; i < maximum; i++) {
                if (i == 0){
                    max = Integer.parseInt(reader.readLine());
                }else{
                    int num = Integer.parseInt(reader.readLine());
                    max = max >= num ? max : num;
                }
            }


            System.out.println(max);
        }
    }
}
