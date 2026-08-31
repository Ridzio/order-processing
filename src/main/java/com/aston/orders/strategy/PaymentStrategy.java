package com.aston.orders.strategy;

/**
 * Стратегия оплаты. Обоснование паттерна: способ оплаты выбирается
 * пользователем в рантайме, а логика проведения платежа сильно отличается
 * между способами. Strategy позволяет добавлять новые способы оплаты,
 * не трогая код обработки заказа (Open/Closed).
 */
public interface PaymentStrategy {

    boolean pay(double amount);

    String getName();
}
