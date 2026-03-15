package com.javarush.task.task08.task0824;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* 
Собираем семейство
*/

public class Solution {
    public static void main(String[] args) {
        Human child1 = new Human("child1", true, 10);
        Human child2 = new Human("child2", false, 12);
        Human child3 = new Human("child3", true, 14);

        Human father = new Human("father", true, 40, child1, child2, child3);
        Human mother = new Human("mother", false, 35, child1, child2, child3);

        Human grandfather1 = new Human("grandfather1", true, 75, mother);
        Human grandfather2 = new Human("grandfather2", true, 70, mother);
        Human grandmother1 = new Human("grandmother1", false, 65, father);
        Human grandmother2 = new Human("grandmother2", false, 60, father);

        for (Human human : new Human[]{grandfather1, grandfather2, grandmother1, grandmother2, father, mother, child1, child2, child3}) {
            System.out.println(human.toString());
        }
    }

    public static class Human {
        String name;
        boolean sex;
        int age;
        List<Human> children = new ArrayList<>();

        public Human(String name, boolean sex, int age) {
            this.name = name;
            this.sex = sex;
            this.age = age;
        }

        public Human(String name, boolean sex, int age, Human... childrens) {
            this.name = name;
            this.sex = sex;
            this.age = age;
            Collections.addAll(children, childrens);
        }

        public String toString() {
            String text = "";
            text += "Имя: " + this.name;
            text += ", пол: " + (this.sex ? "мужской" : "женский");
            text += ", возраст: " + this.age;

            int childCount = this.children.size();
            if (childCount > 0) {
                text += ", дети: " + this.children.get(0).name;

                for (int i = 1; i < childCount; i++) {
                    Human child = this.children.get(i);
                    text += ", " + child.name;
                }
            }
            return text;
        }
    }
}
