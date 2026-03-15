package com.javarush.task.task10.task1015;

import java.util.ArrayList;

/* 
Массив списков строк
*/

public class Solution {
    public static void main(String[] args) {
        ArrayList<String>[] arrayOfStringList = createList();
        printList(arrayOfStringList);
    }

    public static ArrayList<String>[] createList() {
        ArrayList<String>[] arrayOfStringList = new ArrayList[5];
        for (int i = 0; i < 5; i++) {
            ArrayList<String> list = new ArrayList<>();
            list.add(i + " 1");
            list.add(i + " 2");
            list.add(i + " 3");
            list.add(i + " 4");
            list.add(i + " 5");
            arrayOfStringList[i] = list;
        }

        return arrayOfStringList;
    }

    public static void printList(ArrayList<String>[] arrayOfStringList) {
        for (ArrayList<String> list : arrayOfStringList) {
            for (String string : list) {
                System.out.println(string);
            }
        }
    }
}