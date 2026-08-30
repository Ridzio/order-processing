package com.aston.orders.adapter;

import com.aston.orders.strategy.PaymentStrategy;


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
