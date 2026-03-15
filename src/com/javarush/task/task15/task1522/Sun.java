package com.javarush.task.task15.task1522;

/**
 * Create by dmitry on 13.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 13.11.2025
 * @project : javarush-project
 * Class Sun
 */
public class Sun implements Planet {
    private static volatile Sun instance = null;

    private Sun() {

    }
    public static Sun getInstance() {
        if (instance == null) {
            synchronized (Sun.class) {
                if (instance == null) {
                    instance = new Sun();
                }
            }
        }
        return instance;
    }

}
