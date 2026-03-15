package com.javarush.task.task05.task0502;

/* 
Реализовать метод fight
*/

public class Cat {
    public int age;
    public int weight;
    public int strength;

    public Cat() {
    }

    public boolean fight(Cat anotherCat) {
        int a = this.age - anotherCat.age;
        int w = this.weight - anotherCat.weight;
        int s = this.strength - anotherCat.strength;
        
        if (a>0 && w>0 && s>0) return true;
        if (a>0 && w>0 && s<=0) return true;
        if (a>0 && w<=0 && s>0) return true;
        if (a<=0 && w>0 && s>0) return true;
        
        if (a<=0 && w<=0 && s<=0) return false;
        if (a<0 && w<0 && s>=0) return false;
        if (a<0 && w>=0 && s<0) return false;
        if (a>=0 && w<0 && s<0) return false;
        return true;
    }

    public static void main(String[] args) {

    }
}
