package com.javarush.task.task06.task0621;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* 
Родственные связи кошек
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String grantDadName = reader.readLine();
        Cat catGrantDad = new Cat(grantDadName, null, null  );

        String grantMomName = reader.readLine();
        Cat catGrantMom = new Cat(grantMomName, null, null  );

        String dadName = reader.readLine();
        Cat catDad = new Cat(dadName, null, catGrantDad);

        String momName = reader.readLine();
        Cat catMom = new Cat(momName, catGrantMom, null  );

        String sonName = reader.readLine();
        Cat catSon = new Cat(sonName, catMom, catDad);

        String daughterName = reader.readLine();
        Cat catDaughter = new Cat(daughterName, catMom, catDad);

        System.out.println(catGrantDad);
        System.out.println(catGrantMom);
        System.out.println(catDad);
        System.out.println(catMom);
        System.out.println(catSon);
        System.out.println(catDaughter);
    }

    public static class Cat {
        private String name;
        private Cat mom;
        private Cat dad;

        Cat(String name) {
            this.name = name;
        }

        Cat(String name, Cat mom, Cat dad) {
            this.name = name;
            this.mom = mom;
            this.dad = dad;
        }

        @Override
        public String toString() {
            if (mom != null && dad != null)
                return "The cat's name is " + name + ", mother is " + mom.name + ", father is " + dad.name;
            if (mom == null && dad == null)
                return "The cat's name is " + name + ", no mother, no father ";
            if (mom == null)
                return "The cat's name is " + name + ", no mother, " + "father is " + dad.name;
            if (dad == null)
                return "The cat's name is " + name + ", mother is " + mom.name + ", no father ";
            return "";
        }
    }

}
