package com.javarush.task.task16.task1601;

/**
 * Create by dmitry on 13.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 13.11.2025
 * @project : javarush-project
 * Class TestThread
 */
public class TestThread implements Runnable {

    @Override
    public void run() {
        System.out.println("My first thread");
    }
}
