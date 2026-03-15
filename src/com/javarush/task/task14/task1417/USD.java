package com.javarush.task.task14.task1417;

/**
 * Create by dmitry on 23.10.2025
 *
 * @author : Dmitry Chernikov
 * @date : 23.10.2025
 * @project : javarush-project
 * Class USD
 */
public class USD extends Money {
    public USD(double amount) {
        super(amount);
    }

    public String getCurrencyName(){
        return "USD";
    }
}
