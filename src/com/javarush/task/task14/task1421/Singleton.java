package com.javarush.task.task14.task1421;

/**
 * Create by dmitry on 23.10.2025
 *
 * @author : Dmitry Chernikov
 * @date : 23.10.2025
 * @project : javarush-project
 * Class Singleton
 */
final public class Singleton {
    private static Singleton instance = new Singleton();

    private Singleton() {}

    public static Singleton getInstance() {
        return instance;
    }
}
