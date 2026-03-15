package com.javarush.task.task08.task0818;

import java.util.HashMap;
import java.util.Map;

/* 
Только для богачей
*/

public class Solution {
    public static Map<String, Integer> createMap() {
        Map<String, Integer> map = new HashMap<>();
        map.put("Фамилия1", 100);
        map.put("Фамилия2", 200);
        map.put("Фамилия3", 300);
        map.put("Фамилия4", 500);
        map.put("Фамилия5", 100);
        map.put("Фамилия6", 800);
        map.put("Фамилия7", 900);
        map.put("Фамилия8", 750);
        map.put("Фамилия9", 200);
        map.put("Фамилия10", 300);
        return map;
    }

    public static void removeItemFromMap(Map<String, Integer> map) {
        Map<String, Integer> copy = new HashMap<>(map);
        for (Map.Entry<String, Integer> pair : copy.entrySet()) {
            if (pair.getValue() < 500) {
                map.remove(pair.getKey());
            }
        }
    }

    public static void main(String[] args) {

    }
}