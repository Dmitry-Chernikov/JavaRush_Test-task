package com.javarush.task.task08.task0816;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* 
Добрая Зинаида и летние каникулы
*/

public class Solution {
    public static Map<String, Date> createMap() throws ParseException {
        DateFormat dateFormat = new SimpleDateFormat("MM d yyyy", Locale.ENGLISH);
        Map<String, Date> map = new HashMap<>();
        map.put("Фамилия1", dateFormat.parse("04 1 2012"));
        map.put("Фамилия2", dateFormat.parse("09 1 2012"));
        map.put("Фамилия3", dateFormat.parse("05 1 2012"));
        map.put("Фамилия4", dateFormat.parse("06 1 2012"));
        map.put("Фамилия5", dateFormat.parse("07 1 2012"));
        map.put("Фамилия6", dateFormat.parse("08 1 2012"));
        map.put("Фамилия7", dateFormat.parse("10 1 2012"));
        map.put("Фамилия8", dateFormat.parse("01 1 2012"));
        map.put("Фамилия9", dateFormat.parse("02 1 2012"));
        map.put("Фамилия10", dateFormat.parse("03 1 2012"));
        return map;
    }

    public static void removeAllSummerPeople(Map<String, Date> map) {
        Iterator<Map.Entry<String, Date>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Date> entry = iterator.next();
            if (entry.getValue().getMonth() > 4 && entry.getValue().getMonth() < 8) {
                iterator.remove();
            }
        }
    }

    public static void main(String[] args) {

    }
}
