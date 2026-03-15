package com.javarush.task.task15.task1522;

/**
 * Create by dmitry on 13.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 13.11.2025
 * @project : javarush-project
 * Class Earth
 */
public class Earth implements Planet {
    private static volatile Earth instance = null;

    protected Earth() {

    }
    public static Earth getInstance() {
        if (instance == null) {
            synchronized (Earth.class) {
                if (instance == null) {
                    instance = new Earth();
                }
            }
        }
        return instance;
    }
}
