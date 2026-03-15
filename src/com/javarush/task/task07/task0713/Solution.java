package com.javarush.task.task07.task0713;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* 
Играем в Jолушку
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();
        ArrayList<Integer> list4 = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            list1.add(Integer.parseInt(reader.readLine()));
        }

        for (Integer value : list1) {
            if (value % 3 == 0) {
                list2.add(value);
            }
        }

        for (Integer value : list1) {
            if (value % 2 == 0) {
                list3.add(value);
            }
        }

        for (Integer value : list1) {
            if (value % 3 != 0 && value % 2 != 0) {
                list4.add(value);
            }
        }

        printList(list2);
        printList(list3);
        printList(list4);
    }

    public static void printList(ArrayList<Integer> list) {
        for (Integer i : list) {
            System.out.println(i);
        }
    }
}
