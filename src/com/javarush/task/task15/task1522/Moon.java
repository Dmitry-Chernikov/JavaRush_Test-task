package com.javarush.task.task15.task1522;

/**
 * Create by dmitry on 13.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 13.11.2025
 * @project : javarush-project
 * Class Moon
 */
public class Moon implements Planet {
    private static volatile Moon instance = null;

    private Moon() {

    }
    public static Moon getInstance() {
        if (instance == null) {
            synchronized (Earth.class) {
                if (instance == null) {
                    instance = new Moon();
                }
            }
        }
        return instance;
    }
}
