package com.aston.orders.adapter;

/**
 * "Легаси" внешний банковский SDK с несовместимым интерфейсом
 * (другие названия методов, другой порядок и тип аргументов, копейки вместо рублей).
 * Мы не можем его менять — это чужая библиотека.
 */
public class ExternalBankApi {

    public boolean makeTransaction(String accountNumber, long amountInKopecks) {
        System.out.printf("[Внешний банк] Перевод %d коп. на счёт %s%n", amountInKopecks, accountNumber);
        return true;
    }
}
