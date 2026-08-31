package com.aston.orders.adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AdapterTest {

    @Test
    void pay_convertsRublesToKopecksCorrectly() {

        long[] capturedAmount = new long[1];
        ExternalBankApi fakeBankApi = new ExternalBankApi() {
            @Override
            public boolean makeTransaction(String accountNumber, long amountInKopecks) {
                capturedAmount[0] = amountInKopecks;
                return true;
            }
        };

        ExternalBankPaymentAdapter adapter = new ExternalBankPaymentAdapter(fakeBankApi, "40817810000000000001");
        adapter.pay(100.50);

        assertTrue(capturedAmount[0] == 10050, "100.50 руб. должно стать 10050 копеек, получили: " + capturedAmount[0]);
    }

    @Test
    void pay_roundsFractionalKopecksCorrectly() {
        long[] capturedAmount = new long[1];
        ExternalBankApi fakeBankApi = new ExternalBankApi() {
            @Override
            public boolean makeTransaction(String accountNumber, long amountInKopecks) {
                capturedAmount[0] = amountInKopecks;
                return true;
            }
        };

        ExternalBankPaymentAdapter adapter = new ExternalBankPaymentAdapter(fakeBankApi, "40817810000000000001");
        adapter.pay(19.999); // должно округлиться до 2000 копеек

        assertTrue(capturedAmount[0] == 2000, "19.999 руб. должно округлиться до 2000 копеек, получили: " + capturedAmount[0]);
    }
}
