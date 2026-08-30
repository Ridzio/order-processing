package com.aston.orders.chain;

import com.aston.orders.entity.Order;

public class FraudCheckHandler extends OrderValidationHandler {

    private static final double SUSPICIOUS_AMOUNT = 1_000_000;

    @Override
    protected String check(Order order) {
        if (order.getProduct().getPrice() > SUSPICIOUS_AMOUNT) {
            return "Заказ отправлен на ручную проверку антифрод-службой (сумма слишком велика)";
        }
        return null;
    }
}
