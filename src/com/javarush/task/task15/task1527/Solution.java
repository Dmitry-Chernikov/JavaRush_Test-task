package com.javarush.task.task15.task1527;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* 
Парсер реквестов
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String url = reader.readLine();
        // считать параметры после знака ? параметр=значение параметры разделены &
        if(url.contains("?")) {
            String[] params = url.substring(url.indexOf("?") + 1).split("&");
            for (String param : params) {
                if (param.contains("=")) {
                    System.out.print(param.substring(0,param.indexOf("=")) + " ");
                } else {
                    System.out.print(param + " ");
                }
            }
            System.out.println();
            for (String param : params) {
                if (param.contains("=")) {
                    if (param.substring(0, param.indexOf("=")).equals("obj")) {
                        String s = param.substring(param.indexOf("=") + 1);
                        // если число s число типа double
                        if (s.matches("\\d+\\.?\\d*")) {
                            alert(Double.parseDouble(param.substring(param.indexOf("=") + 1)));
                        }else {
                            alert(s);
                        }

                    }
                }
            }
        }
    }

    public static void alert(double value) {
        System.out.println("double: " + value);
    }

    public static void alert(String value) {
        System.out.println("String: " + value);
    }
}
