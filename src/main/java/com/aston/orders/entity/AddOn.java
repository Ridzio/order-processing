package com.aston.orders.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Дополнительный товар/услуга, привязанная к конкретному {@link Product}
 * (например: защитное стекло, гарантия). Именно набор выбранных AddOn
 * формирует итоговую цену через цепочку декораторов
 * (см. {@link com.aston.orders.decorator.AddOnDecorator}).
 */
@Getter
@AllArgsConstructor
public class AddOn {

    private final String name;
    private final double price;

    @Override
    public String toString() {
        return name + " (+" + price + " руб.)";
    }
}
