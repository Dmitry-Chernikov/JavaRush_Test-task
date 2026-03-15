package com.javarush.task.task15.task1530;

/**
 * Create by dmitry on 13.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 13.11.2025
 * @project : javarush-project
 * Class LatteMaker
 */
public class LatteMaker extends DrinkMaker {
    @Override
    void getRightCup() {
        System.out.println("Берем чашку для латте");
    }

    @Override
    void putIngredient() {
        System.out.println("Делаем молоко с пенкой");
    }

    @Override
    void pour() {
        System.out.println("Заливаем кофе");
    }
}
