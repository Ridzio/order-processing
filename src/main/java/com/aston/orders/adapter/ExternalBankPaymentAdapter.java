package com.aston.orders.adapter;

import com.aston.orders.strategy.PaymentStrategy;

/**
 * Обоснование паттерна: {@link ExternalBankApi} — сторонняя библиотека
 * с несовместимым интерфейсом (другой метод, другие единицы измерения).
 * Adapter превращает её в обычный {@link PaymentStrategy}, чтобы остальной
 * код (в т.ч. Chain of Responsibility ниже) работал с единым интерфейсом
 * оплаты и не знал о деталях внешнего API.
 */
public class ExternalBankPaymentAdapter implements PaymentStrategy {

    private final ExternalBankApi bankApi;
    private final String accountNumber;

    public ExternalBankPaymentAdapter(ExternalBankApi bankApi, String accountNumber) {
        this.bankApi = bankApi;
        this.accountNumber = accountNumber;
    }

    @Override
    public boolean pay(double amount) {
        long amountInKopecks = Math.round(amount * 100);
        return bankApi.makeTransaction(accountNumber, amountInKopecks);
    }

    @Override
    public String getName() {
        return "Оплата через внешний банк (Adapter)";
    }
}
