package com.aston.orders.strategy;

public class PayPalPaymentStrategy implements PaymentStrategy {

    private final String email;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        System.out.printf("Списываем %.2f руб. через PayPal аккаунт %s%n", amount, email);
        return true;
    }

    @Override
    public String getName() {
        return "Оплата через PayPal";
    }
}
