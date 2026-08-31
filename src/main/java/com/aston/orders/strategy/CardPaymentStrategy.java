package com.aston.orders.strategy;

public class CardPaymentStrategy implements PaymentStrategy {

    private final String cardNumber;

    public CardPaymentStrategy(String cardNumber) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Номер карты должен состоять ровно из 16 цифр");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        System.out.printf("Списываем %.2f руб. с карты %s%n", amount, maskCard());
        return true;
    }

    @Override
    public String getName() {
        return "Оплата картой";
    }

    private String maskCard() {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
