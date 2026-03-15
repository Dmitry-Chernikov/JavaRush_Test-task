package com.javarush.task.task15.task1530;

/**
 * Create by dmitry on 13.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 13.11.2025
 * @project : javarush-project
 * Class DrinkMaker
 */
public abstract class DrinkMaker {
    abstract void getRightCup(); // получаем подходящую чашку
    abstract void putIngredient(); // кладем ингредиенты
    abstract void pour(); // заливаем жидкость

    public void makeDrink(){
        getRightCup();
        putIngredient();
        pour();
    }
}
