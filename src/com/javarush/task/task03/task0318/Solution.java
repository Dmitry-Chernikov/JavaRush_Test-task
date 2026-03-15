package com.javarush.task.task03.task0318;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* 
План по захвату мира
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        int value = Integer.parseInt(reader.readLine());
        String name = reader.readLine();
        
        System.out.println(name + " захватит мир через " + value + " лет. Му-ха-ха!" );
    }
}
