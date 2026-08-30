package com.aston.orders.strategy;


public interface PaymentStrategy {

    boolean pay(double amount);

    String getName();
}
