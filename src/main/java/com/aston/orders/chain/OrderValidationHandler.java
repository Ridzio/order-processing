package com.aston.orders.chain;

import com.aston.orders.entity.Order;


public abstract class OrderValidationHandler {

    private OrderValidationHandler next;

    public OrderValidationHandler setNext(OrderValidationHandler next) {
        this.next = next;
        return next;
    }


    public final String validate(Order order) {
        String error = check(order);
        if (error != null) {
            return error;
        }
        if (next != null) {
            return next.validate(order);
        }
        return null;
    }

    protected abstract String check(Order order);
}
