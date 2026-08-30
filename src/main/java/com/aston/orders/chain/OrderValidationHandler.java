package com.aston.orders.chain;

import com.aston.orders.entity.Order;

/**
 * Обоснование паттерна: перед оплатой заказ должен пройти несколько
 * независимых проверок (склад, антифрод, способ оплаты). Список проверок
 * будет расти, и порядок важен (нет смысла проверять фрод, если товара
 * нет на складе). Chain of Responsibility позволяет добавлять/переставлять
 * проверки, не трогая существующие.
 */
public abstract class OrderValidationHandler {

    private OrderValidationHandler next;

    public OrderValidationHandler setNext(OrderValidationHandler next) {
        this.next = next;
        return next;
    }

    /**
     * @return null, если заказ прошёл проверку, иначе — текст ошибки
     */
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
