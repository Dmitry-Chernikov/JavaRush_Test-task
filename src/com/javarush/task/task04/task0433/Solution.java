package com.javarush.task.task04.task0433;

/* 
Гадание на долларовый счет
*/

public class Solution {
    public static void main(String[] args) {
        int n = 10;
        int i = 0, j = 0;
       
        while ( i++ < n){
            while ( j++ < n){
                System.out.print("S");
            }
            j = 0;
            System.out.println();
        }       

    }
}
