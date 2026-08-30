package com.aston.orders.chain;

import com.aston.orders.entity.Order;
import com.aston.orders.strategy.PaymentStrategy;

public class PaymentCheckHandler extends OrderValidationHandler {

    private final PaymentStrategy paymentStrategy;

    public PaymentCheckHandler(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    @Override
    protected String check(Order order) {
        if (paymentStrategy == null) {
            return "Не выбран способ оплаты";
        }
        return null;
    }
}
