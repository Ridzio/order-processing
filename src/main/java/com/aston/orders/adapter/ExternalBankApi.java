package com.aston.orders.adapter;

public class ExternalBankApi {

    public boolean makeTransaction(String accountNumber, long amountInKopecks) {
        System.out.printf("[Внешний банк] Перевод %d коп. на счёт %s%n", amountInKopecks, accountNumber);
        return true;
    }
}
