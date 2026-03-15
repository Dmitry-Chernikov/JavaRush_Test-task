package com.javarush.task.task08.task0828;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.Month;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* 
Номер месяца
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        List<String> list = new ArrayList<>();
        String month = reader.readLine();
        //list.add("January");
        //list.add("February");
        //list.add("March");
        //list.add("April");
        //list.add("May");
        //list.add("June");
        //list.add("July");
        //list.add("August");
        //list.add("September");
        //list.add("October");
        //list.add("November");
        //list.add("December");

        //for (int i = 0; i < list.size(); i++) {
        //    if (list.get(i).equals(month)) {
        //        System.out.println(month + " is the " + (i+1) + " month");
        //    }
        //}

        System.out.println(month + " is the " + Month.valueOf(month.toUpperCase()).getValue() + " month");
    }
}
