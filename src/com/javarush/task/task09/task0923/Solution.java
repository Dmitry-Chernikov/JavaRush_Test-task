package com.javarush.task.task09.task0923;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* 
Гласные и согласные
*/

public class Solution {
    public static char[] vowels = new char[]{'а', 'я', 'у', 'ю', 'и', 'ы', 'э', 'е', 'о', 'ё'};

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        char[] chars = reader.readLine().toCharArray();
        List<Character> listVowels = new ArrayList<>();
        List<Character> listConsonants = new ArrayList<>();

        for (char aChar : chars) {
            if (isVowel(aChar)) {
                listVowels.add(aChar);
                listVowels.add(' ');
            } else {
                if (aChar != ' ') {
                    listConsonants.add(aChar);
                    listConsonants.add(' ');
                }
            }
        }
        for (Character character : listVowels) {
            System.out.print(character);
        }
        System.out.println("");
        for (Character character : listConsonants) {
            System.out.print(character);
        }
    }

    // метод проверяет, гласная ли буква
    public static boolean isVowel(char character) {
        character = Character.toLowerCase(character);  // приводим символ в нижний регистр - от заглавных к строчным буквам
        for (char vowel : vowels) {  // ищем среди массива гласных
            if (character == vowel) {
                return true;
            }
        }
        return false;
    }
}